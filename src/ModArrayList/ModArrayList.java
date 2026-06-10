package ModArrayList;

import java.util.ArrayList;

public class ModArrayList extends ArrayList<Integer> {
    public int getUsingMod(int index) {
        int size = this.size();
        int modifiedIndex = Math.abs(index) % size;
        return this.get(modifiedIndex);
    }
}
