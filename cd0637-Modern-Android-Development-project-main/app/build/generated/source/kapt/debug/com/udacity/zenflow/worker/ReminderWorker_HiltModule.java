package com.udacity.zenflow.worker;

import androidx.hilt.work.WorkerAssistedFactory;
import androidx.work.ListenableWorker;
import dagger.Binds;
import dagger.Module;
import dagger.hilt.InstallIn;
import dagger.hilt.codegen.OriginatingElement;
import dagger.hilt.components.SingletonComponent;
import dagger.multibindings.IntoMap;
import dagger.multibindings.StringKey;

@Module
@InstallIn(SingletonComponent.class)
@OriginatingElement(
    topLevelClass = ReminderWorker.class
)
public interface ReminderWorker_HiltModule {
  @Binds
  @IntoMap
  @StringKey("com.udacity.zenflow.worker.ReminderWorker")
  WorkerAssistedFactory<? extends ListenableWorker> bind(ReminderWorker_AssistedFactory factory);
}
