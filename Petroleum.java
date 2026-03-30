class Petroleum {

    String items[] = new String[15];
    int index;

    public void add(String name) {
        if (name != null && !name.isEmpty() && index < items.length) {
            items[index++] = name;
        }
    }

    public void display() {
        for (String s : items) {
            if (s != null) {
                System.out.println(s);
            }
        }
    }

    public boolean search(String name) {
        for (String s : items) {
            if (s != null && s.equalsIgnoreCase(name)) {
                return true;
            }
        }
        return false;
    }

    public boolean update(String oldName, String newName) {
        for (int i = 0; i < items.length; i++) {
            if (items[i] != null && items[i].equalsIgnoreCase(oldName)) {
                items[i] = newName;
                return true;
            }
        }
        return false;
    }

    public boolean delete(String name) {
        for (int i = 0; i < items.length; i++) {
            if (items[i] != null && items[i].equalsIgnoreCase(name)) {
                items[i] = null;
                return true;
            }
        }
        return false;
    }
}