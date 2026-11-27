package com.udacity.zenflow.di;

@dagger.Module()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\'\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\'J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\tH\'\u00a8\u0006\u000b"}, d2 = {"Lcom/udacity/zenflow/di/AppModule;", "", "()V", "bindJournalRepository", "Lcom/udacity/zenflow/data/JournalRepository;", "impl", "Lcom/udacity/zenflow/data/RoomJournalRepository;", "bindTimeProvider", "Lcom/udacity/zenflow/util/TimeProvider;", "Lcom/udacity/zenflow/util/SystemTimeProvider;", "Companion", "app_debug"})
@dagger.hilt.InstallIn(value = {dagger.hilt.components.SingletonComponent.class})
public abstract class AppModule {
    @org.jetbrains.annotations.NotNull()
    public static final com.udacity.zenflow.di.AppModule.Companion Companion = null;
    
    public AppModule() {
        super();
    }
    
    @dagger.Binds()
    @org.jetbrains.annotations.NotNull()
    public abstract com.udacity.zenflow.util.TimeProvider bindTimeProvider(@org.jetbrains.annotations.NotNull()
    com.udacity.zenflow.util.SystemTimeProvider impl);
    
    @dagger.Binds()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public abstract com.udacity.zenflow.data.JournalRepository bindJournalRepository(@org.jetbrains.annotations.NotNull()
    com.udacity.zenflow.data.RoomJournalRepository impl);
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004H\u0007\u00a8\u0006\n"}, d2 = {"Lcom/udacity/zenflow/di/AppModule$Companion;", "", "()V", "provideDatabase", "Lcom/udacity/zenflow/data/ZenFlowDatabase;", "context", "Landroid/content/Context;", "provideJournalDao", "Lcom/udacity/zenflow/data/JournalDao;", "database", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @dagger.Provides()
        @javax.inject.Singleton()
        @org.jetbrains.annotations.NotNull()
        public final com.udacity.zenflow.data.ZenFlowDatabase provideDatabase(@dagger.hilt.android.qualifiers.ApplicationContext()
        @org.jetbrains.annotations.NotNull()
        android.content.Context context) {
            return null;
        }
        
        @dagger.Provides()
        @org.jetbrains.annotations.NotNull()
        public final com.udacity.zenflow.data.JournalDao provideJournalDao(@org.jetbrains.annotations.NotNull()
        com.udacity.zenflow.data.ZenFlowDatabase database) {
            return null;
        }
    }
}