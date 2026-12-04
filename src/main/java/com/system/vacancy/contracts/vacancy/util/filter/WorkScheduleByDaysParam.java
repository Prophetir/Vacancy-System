package com.system.vacancy.contracts.vacancy.util.filter;

/**
 * График работы
 * **/
public enum WorkScheduleByDaysParam {

    SEVEN_ON_ZERO_OFF,  // 7/0
    SIX_ON_ONE_OFF,     // 6/0
    FIVE_ON_TWO_OFF,    // 5/2
    FOUR_ON_FOUR_OFF,   // 4/4
    FOUR_ON_THREE_OFF,  // 4/3
    FOUR_ON_TWO_OFF,    // 4/2
    THREE_ON_THREE_OFF, // 3/3
    THREE_ON_TWO_OFF,   // 3/2
    TWO_ON_TWO_OFF,     // 2/2
    TWO_ON_ONE_OFF,     // 2/1
    ONE_ON_THREE_OFF,   // 1/3
    ONE_ON_TWO_OFF,     // 1/2
    WEEKEND,  // По выходным
    FLEXIBLE, // Свободный
    OTHER     // Другое
}
