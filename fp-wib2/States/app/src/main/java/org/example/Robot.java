package org.example;



public class Robot {
    private RobotState state = RobotState.HIGH; // Initialer Zustand;
    private int reward;
    private boolean asleep;

public RobotState getState(){
return state;
}

public int getReward(){
    return reward;
}
public boolean isAsleep(){
return asleep;
}

public void sleep(){
    asleep = true;
    System.out.println("Der Roboter schläft jetzt");
}

public String idle(){
    if(!asleep){
        reward += 1;
        return "Idling succesful, gained one reward now in state" + state ;
    }
    return "Cannot idle, robot is asleep";

}

public String recharge(){
    if(state == RobotState.HIGH){
        return "Robot is already in state HIGH ";
    }else{
        state = RobotState.HIGH;
        return "The state is now HIGH";
    }
    
}
public String work(){
if(state == RobotState.EMPTY){
    asleep = true;
    reward -= 5;
    return " The robot is asleep and loses 5 rewards";
}else{
    reward +=3;
    return "the robot has now ganied 3 rewards";
}
}
}

