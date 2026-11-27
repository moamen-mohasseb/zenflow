package com.udacity.zenflow;

import dagger.hilt.InstallIn;
import dagger.hilt.codegen.OriginatingElement;
import dagger.hilt.components.SingletonComponent;
import dagger.hilt.internal.GeneratedEntryPoint;

@OriginatingElement(
    topLevelClass = ZenFlowApp.class
)
@GeneratedEntryPoint
@InstallIn(SingletonComponent.class)
public interface ZenFlowApp_GeneratedInjector {
  void injectZenFlowApp(ZenFlowApp zenFlowApp);
}
