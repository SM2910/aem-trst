package com.truist.aem.truistproject.core.aemglobalcomp.services;

public interface TruistRunModeService {
    String[] getRunModes();

    String getRunModeString();
    boolean isPublisherMode();
}
