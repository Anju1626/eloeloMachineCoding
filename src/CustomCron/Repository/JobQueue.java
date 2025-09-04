package CustomCron.Repository;

import CustomCron.Entity.CronJob;

import java.util.PriorityQueue;

public class JobQueue {
    public PriorityQueue<CronJob> queue;

    //TODO: implement comparator on scheduleTimestamp
}
