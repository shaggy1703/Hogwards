package ru.hogwarts.school.service;

import org.springframework.stereotype.Service;
import ru.hogwarts.school.model.Faculty;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class FacultyService {
    private final Map<Long, Faculty> faculties = new HashMap<>();
    private long currentId = 1;

    public Faculty create(Faculty faculty) {
        faculty.setId(currentId++);
        faculties.put(faculty.getId(), faculty);
        return faculty;
    }

    public Faculty read(Long id) {
        return faculties.get(id);
    }

    public Faculty update(Faculty faculty) {
        if (!faculties.containsKey(faculty.getId())) {
            return null;
        }
        faculties.put(faculty.getId(), faculty);
        return faculty;
    }

    public void delete(Long id) {
        faculties.remove(id);
    }

    public Collection<Faculty> findByColor(String color) {
        return faculties.values().stream()
                .filter(f -> Objects.equals(f.getColor(), color))
                .collect(Collectors.toList());
    }
}