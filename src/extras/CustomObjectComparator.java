package extras;

import java.util.Comparator;

public class CustomObjectComparator implements Comparator<CustomObject> {

    @Override
    public int compare(CustomObject o1, CustomObject o2) {
        return Integer.compare(o1.getAge(), o2.getAge());
    }
}
 