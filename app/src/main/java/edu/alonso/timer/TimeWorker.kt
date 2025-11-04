package edu.alonso.timer

import android.content.Context
import androidx.work.Worker
import androidx.work.WorkerParameters

const val KEY_MILLISECONDS_REMAINING = "edu.alonso.timer.MILLIS_LEFT"

class TimerWorker(context: Context, parameters: WorkerParameters) :
    Worker(context, parameters) {

    override fun doWork(): Result {

        // Get remaining milliseconds from MainActivity
        val remainingMillis = inputData.getLong(KEY_MILLISECONDS_REMAINING, 0)

        // Can't continue without remaining time
        if (remainingMillis == 0L) {
            return Result.failure()
        }

        // Create notification channel for all notifications
        createTimerNotificationChannel()

        // Start a new TimerModel
        val timerModel = TimerModel()
        timerModel.start(remainingMillis)

        while (timerModel.isRunning) {

            // New notification shows remaining time
            createTimerNotification(timerModel.toString())

            // Wait one second
            Thread.sleep(1000)

            if (timerModel.remainingMilliseconds == 0L) {
                timerModel.stop()

                // Last notification
                createTimerNotification("Timer is finished!")
            }
        }

        return Result.success()
    }

    private fun createTimerNotificationChannel() {
        // TODO: Create a notification channel
    }

    private fun createTimerNotification(text: String) {
        // TODO: Create a notification
    }
}

