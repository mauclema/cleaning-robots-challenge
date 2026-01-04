package com.volkswagen.digital.hub.application.services;

import com.volkswagen.digital.hub.domain.*;
import com.volkswagen.digital.hub.domain.ports.in.CleanUpUseCase;
import com.volkswagen.digital.hub.domain.valueObject.Pose;

import java.util.List;

public class CleaningFactoryService implements CleanUpUseCase {
    @Override
    public List<Pose> cleanUp(WorkSpace workSpace, List<DeployedRobotInstructions> deployedRobostInstructions) {
        Factory factory = new Factory(workSpace, deployedRobostInstructions);

        return factory.cleanFloor();
    }

}
