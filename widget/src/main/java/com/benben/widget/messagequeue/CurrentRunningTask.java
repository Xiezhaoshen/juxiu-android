package com.benben.widget.messagequeue;

public class CurrentRunningTask {
    private static InTask sCurrentShowingTask;

    public static void setCurrentShowingTask(InTask task) {
        sCurrentShowingTask = task;
    }

    public static void removeCurrentShowingTask() {
        sCurrentShowingTask = null;
    }

    public static InTask getCurrentShowingTask() {
        return sCurrentShowingTask;
    }

    public static boolean getCurrentShowingStatus() {
        return sCurrentShowingTask != null && sCurrentShowingTask.getStatus();
    }


}