package org.example.interfaces;

import java.util.ArrayList;

public interface Identifiable<T> {
    int searchById(ArrayList<T> list, int id);
}
