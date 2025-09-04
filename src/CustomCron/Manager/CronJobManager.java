package CustomCron.Manager;

import CustomCron.Entity.CronJob;
import CustomCron.Repository.CronExpressionStore;
import CustomCron.Repository.JobQueue;

import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;

import static java.lang.Thread.sleep;

public class CronJobManager {   //Publisher
    CronExpressionStore cronExpressionStore;
    JobQueue jobQueue;

    public CronJobManager(CronExpressionStore cronExpressionStore, JobQueue jobQueue) {
        this.cronExpressionStore = cronExpressionStore;
        this.jobQueue = jobQueue;
    }

    public void jobEnqueue() {
        while(true) {
            Map<String, Method> cronExpressions = cronExpressionStore.cronExpressions;

            for (String cronExpression : cronExpressions.keySet()) {
                CronJob cronJob = new CronJob();

                Method method = cronExpressions.get(cronExpression);

                cronJob.scheduledDate = util.nextScheduledDate(cronExpression);


                cronJob.thread = new Thread(String.valueOf(method)); //how to create thread for a given method?
                //create on the go

                jobQueue.queue.add(cronJob);
            }

            sleep(1);       //is it required?
        }
    }
}


/*
* Pre-generation:
*
* expression |  nextScheduledDate (not in queue)
* -> loop : find all schedule dates < (now + 5 minutes)
*
*
*
*
* */
