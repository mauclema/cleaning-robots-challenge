package com.volkswagen.digital.hub.infraestructure.in;

import com.volkswagen.digital.hub.application.services.CleaningFactoryService;
import com.volkswagen.digital.hub.domain.valueObject.Pose;
import com.volkswagen.digital.hub.infraestructure.in.dto.RobotInputParserDto;
import com.volkswagen.digital.hub.infraestructure.in.mapper.RobotInputParserMapper;

import java.util.List;
import java.util.Scanner;

public class CleaingRobotCliAdpater {

    private final CleaningFactoryService cleaningFactoryService = new CleaningFactoryService();

    public void listen() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Input instructions (double ENTER to execute):");

        StringBuilder inputBuilder = new StringBuilder();

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            if (line == null || line.isBlank()) {
                break;
            }
            inputBuilder.append(line).append("\n");
        }

        String input = inputBuilder.toString();


        try {
            RobotInputParserDto robotInputParserDto = RobotInputParserMapper.parse(input);
            List<Pose> result = cleaningFactoryService.cleanUp(robotInputParserDto.workSpace(), robotInputParserDto.deployedRobotsInstructions());
            System.out.println("\nFinal coordinates and orientation of each robot:");
            result.forEach(System.out::println);

        } catch (Exception e) {
            System.err.println("An error occurred while processing robot instructions:" + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}