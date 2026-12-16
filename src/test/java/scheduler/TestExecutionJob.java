
package scheduler;

import java.io.File;

import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.quartz.DisallowConcurrentExecution;

@DisallowConcurrentExecution
public class TestExecutionJob implements Job {

    @Override
    public void execute(JobExecutionContext context)
            throws JobExecutionException {

        System.out.println("==================================");
        System.out.println("JPetStore Automation Started");
        System.out.println("==================================");

        try {
            String projectPath =
                "C:\\Users\\pyadav\\Desktop\\Parmanand Yadav\\SeleniumWithJava\\JpetStoreDemo";

            ProcessBuilder builder = new ProcessBuilder(
                "cmd.exe", "/c", "mvn clean test"
            );

            builder.directory(new File(projectPath));
            builder.inheritIO();

            Process process = builder.start();

            int exitCode = process.waitFor();
 
            if (exitCode == 0) {
                System.out.println("Automation tests PASSED!");
            } else {
                System.out.println("Automation tests FAILED!");
            }

        } catch (Exception e) {
            throw new JobExecutionException(
                "Unable to execute Maven tests.", e
            );
        }

        System.out.println("JPetStore Automation Finished.");
    }
}
