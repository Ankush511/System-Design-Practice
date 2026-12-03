package com.systemdesign.elevatorsystem;

import com.systemdesign.elevatorsystem.enums.ElevatorDirection;

import java.util.List;

public interface ElevatorSelectionStrategy {
    ElevatorController selectElevator(List<ElevatorController> controllers,
                                      int reqeustFloor,
                                      ElevatorDirection direction);
}