package framework.reports;
import com.aventstack.extentreports.ExtentReports;

public class ExtentManager {
    static ExtentReports extent=new ExtentReports();
    public static ExtentReports getInstance(){
        return extent;

    }


}
