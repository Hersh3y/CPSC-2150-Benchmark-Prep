package edu.example.eventdesk.factorymethod.factories;

import edu.example.eventdesk.factorymethod.PassModels.Pass;

public interface IFactory {
  Pass makePass(String attendee);
}
