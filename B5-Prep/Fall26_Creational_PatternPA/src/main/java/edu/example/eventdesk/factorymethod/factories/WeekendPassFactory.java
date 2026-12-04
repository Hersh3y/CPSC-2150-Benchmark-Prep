package edu.example.eventdesk.factorymethod.factories;

import edu.example.eventdesk.factorymethod.PassModels.Pass;
import edu.example.eventdesk.factorymethod.PassModels.WeekendPass;

public class WeekendPassFactory implements IFactory {

  @Override
  public Pass makePass(String attendee) {
    return new WeekendPass(attendee);
  }
}
