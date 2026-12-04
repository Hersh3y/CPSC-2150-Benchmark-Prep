package edu.example.eventdesk.factorymethod.factories;

import edu.example.eventdesk.factorymethod.PassModels.Pass;
import edu.example.eventdesk.factorymethod.PassModels.DayPass;

public class DayPassFactory implements IFactory{

  @Override
  public Pass makePass(String attendee) {
    return new DayPass(attendee);
  }
}
