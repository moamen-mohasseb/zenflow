package com.udacity.zenflow.worker;

import androidx.hilt.work.WorkerAssistedFactory;
import dagger.assisted.AssistedFactory;

@AssistedFactory
public interface ReminderWorker_AssistedFactory extends WorkerAssistedFactory<ReminderWorker> {
}
