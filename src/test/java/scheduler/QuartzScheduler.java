
package scheduler;

//import static org.quartz.CronScheduleBuilder.cronSchedule;
import static org.quartz.JobBuilder.newJob;
import static org.quartz.TriggerBuilder.newTrigger;

import java.util.TimeZone;
import static org.quartz.CronScheduleBuilder.cronSchedule;
import org.quartz.JobDetail;
import org.quartz.Scheduler;
import org.quartz.Trigger;
import org.quartz.impl.StdSchedulerFactory;

public class QuartzScheduler {

    public static void main(String[] args) throws Exception {

        // 1. Create Quartz Scheduler
        Scheduler scheduler =
                StdSchedulerFactory.getDefaultScheduler();

        // 2. Define the Job
        JobDetail job = newJob(TestExecutionJob.class)
                .withIdentity("jpetstoreJob", "automationGroup")
                .build();

        // 3. Define the Trigger for after specified interval like   .withIntervalInMinutes(second)
        
//        Trigger trigger = newTrigger()
//                .withIdentity("jpetstoreTrigger", "automationGroup")
//                .startAt(new java.util.Date(
//                        System.currentTimeMillis() + 5000))
//                .withSchedule(
//                        simpleSchedule()
//                                .withIntervalInMinutes(3)
//                                .repeatForever()
//                )
//                .build();
        
        
        
        // This Trigger for at specific time like : 8:30 PM or 9:00AM.....
        
        TimeZone zone = TimeZone.getTimeZone("Asia/Kolkata");
        Trigger trigger = newTrigger()
                .withIdentity("dailyTrigger", "automationGroup")
                .withSchedule(
                		cronSchedule("0 00 18 * * ?")
                        .inTimeZone(zone)
                ) 
                .build();
        
        
        
        

        // 4. Schedule the Job
        scheduler.scheduleJob(job, trigger);
   
        // 5. Start Scheduler
        scheduler.start();

        System.out.println("==================================");
        System.out.println("Quartz Scheduler Started!");
        System.out.println("First execution: After 5 seconds");
        System.out.println("Next executions: Every 15 minutes");
        System.out.println("==================================");

        // 6. Shutdown gracefully when application stops
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            try {
                scheduler.shutdown();
                System.out.println("Quartz Scheduler Stopped.");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }));

        // 7. Keep the scheduler running
        new java.util.concurrent.CountDownLatch(1).await();
    }
}
