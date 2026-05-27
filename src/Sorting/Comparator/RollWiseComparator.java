package Sorting.Comparator;

import java.util.Comparator;

public class RollWiseComparator implements Comparator<Student> {
    @Override
    public int compare(Student s1, Student s2) {
        if(s1.getRno() > s2.getRno()) return 1;
        else if(s1.getRno() < s2.getRno()) return -1;
        else return 0;
    }
}
