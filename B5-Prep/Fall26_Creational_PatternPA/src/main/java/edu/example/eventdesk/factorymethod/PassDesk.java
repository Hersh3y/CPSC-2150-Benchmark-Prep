package edu.example.eventdesk.factorymethod;

import edu.example.eventdesk.factorymethod.PassModels.DayPass;
import edu.example.eventdesk.factorymethod.PassModels.Pass;
import edu.example.eventdesk.factorymethod.PassModels.WeekendPass;
import edu.example.eventdesk.factorymethod.factories.DayPassFactory;
import edu.example.eventdesk.factorymethod.factories.IFactory;
import edu.example.eventdesk.factorymethod.factories.WeekendPassFactory;

public class PassDesk {
    public Pass issuePass(String attendee, boolean weekend) {
        // TODO: Route pass creation through the common factory type.
        IFactory factory = weekend ? new WeekendPassFactory() : new DayPassFactory();
        return factory.makePass(attendee);
    }
}
