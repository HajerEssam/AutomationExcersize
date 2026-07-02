package utils;

import org.testng.*;

import java.io.File;

public class TestNgListener implements ISuiteListener, ITestListener, IInvokedMethodListener {
    @Override
    public void onStart(ISuite suite) {
        System.out.println("Hiiii");
        PropertiesReader.loadProperties();
    }

    @Override
    public void onFinish(ISuite suite) {
        System.out.println("Execution is finished ... Thank you !.. ");
        try {
            // Generate report
            String[] generateCmd = {"cmd.exe", "/c", "mvn allure:report"};
            Process genProcess = new ProcessBuilder(generateCmd)
                    .inheritIO()
                    .start();
            genProcess.waitFor();
            System.out.println("Allure report generated successfully!");

            String reportPath = System.getProperty("user.dir") + "\\target\\allure-report";

            // Serve report (optional)
            File htmlFile = new File(reportPath + "\\index.html");
            if (htmlFile.exists()) {
                java.awt.Desktop.getDesktop().browse(htmlFile.toURI());
                System.out.println("Allure report opened in browser!");
            }
            System.out.println("Allure report is being served at http://localhost:####/ (Press Ctrl+C to stop)");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("Test started : " + result.getMethod().getDescription());
    }
}
