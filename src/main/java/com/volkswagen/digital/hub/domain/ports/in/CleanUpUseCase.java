package com.volkswagen.digital.hub.domain.ports.in;

import com.volkswagen.digital.hub.domain.*;
import com.volkswagen.digital.hub.domain.valueObject.Pose;

import java.util.List;

public interface CleanUpUseCase {
    List<Pose> cleanUp(WorkSpace workSpace, List<DeployedRobotInstructions> deployedRobotsInstructions);

}
