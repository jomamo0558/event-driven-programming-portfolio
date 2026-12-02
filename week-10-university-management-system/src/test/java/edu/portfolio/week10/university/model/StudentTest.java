package edu.portfolio.week10.university.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StudentTest {
    @Test void rejectsBlankRequiredFields(){assertThrows(IllegalArgumentException.class,()->new Student(1," ","A","B","a@b.test","Program"));}
    @Test void exposesMutableObservableProperties(){Student s=new Student(1,"S1","A","B","a@b.test",null);s.firstNameProperty().set("Changed");assertEquals("Changed",s.getFirstName());assertEquals("Unassigned",s.getProgramName());}
}
