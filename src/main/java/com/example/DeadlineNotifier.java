package com.example;

import java.time.LocalDate;
import java.util.List;

import de.mobanisto.toast4j.*;
import de.mobanisto.wintoast.WinToastTemplate.WinToastTemplateType;

public class DeadlineNotifier {

    public void deadlineNotify(List<TaskItem> taskItems) {
        // Windowsトースト通知 とりあえず表示成功
        Thread thread = new Thread(() -> {
            Toaster toaster = Toaster.forAumi("TaskBell");
            toaster.initializeShortcut("TaskBell", true);

            if (!toaster.initialize()) {
                System.err.println("Toasterの初期化に失敗");
                return;
            }

            LocalDate today = LocalDate.now();

            for (TaskItem taskItem : taskItems) {
                LocalDate deadline = taskItem.getDeadline();

                if (deadline != null && deadline.isBefore(today)) {
                    toaster.showToast(
                        new ToastBuilder(WinToastTemplateType.ToastText02)
                            .setLine1(taskItem.getCourse())
                            .setLine2(taskItem.getContent() + "：今日が締切です")
                            .build(),
                        new DefaultToastHandler()
                    );
                }
            }
        });
        thread.setDaemon(true);
        thread.start();
    }
}