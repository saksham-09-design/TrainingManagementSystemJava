package org.example.interfaces;

import java.util.ArrayList;

public interface Nameable<T> {
    int searchByName(ArrayList<T> list, String name);
}
