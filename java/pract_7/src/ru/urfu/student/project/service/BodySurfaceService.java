package ru.urfu.student.project.service;

import ru.urfu.student.project.model.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class BodySurfaceService {
    private final List<Measurement> history = new ArrayList<>();

    public Measurement createMeasurement(Person p) {
        Measurement m = new Measurement(p.getName(), p.getGender(), p.getWeight(), p.getHeight(), p.calculateBodySurface());
        history.add(m);
        return m;
    }

    public List<Measurement> getHistorySorted() {
        List<Measurement> sorted = new ArrayList<>(history);
        Collections.sort(sorted);
        return sorted;
    }

    public List<Measurement> filterByGender(Gender gender) {
        return history.stream()
                .filter(m -> m.gender() == gender)
                .collect(Collectors.toList());
    }

    public double getTotalSurface() {
        return history.stream()
                .mapToDouble(Measurement::bodySurface)
                .sum();
    }

    public boolean isEmpty() {
        return history.isEmpty();
    }
}