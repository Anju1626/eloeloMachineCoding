package CustomCron.Manager;

import CustomCron.Entity.CronJob;
import CustomCron.Repository.CronExpressionStore;
import CustomCron.Repository.JobQueue;

public class CronJobExecutor {  //Consumer
    JobQueue jobQueue;

    public CronJobExecutor(JobQueue jobQueue) {
        this.jobQueue = jobQueue;
    }

    public void jobExecutor() {
        while(true) {
            while (!jobQueue.queue.isEmpty()) {
                CronJob job = jobQueue.queue.peek();
                if(System.currentTimeMillis() >= job.scheduledDate.getTime()) {
                    executeJob(job);
                    jobQueue.queue.remove();

                    //
                }
            }
        }
    }

    public void executeJob(CronJob job) {
        job.thread.start();
    }
}
