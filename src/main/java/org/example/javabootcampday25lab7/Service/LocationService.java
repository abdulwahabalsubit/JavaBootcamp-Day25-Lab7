package org.example.javabootcampday25lab7.Service;

import org.example.javabootcampday25lab7.Model.Location;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class LocationService {

    ArrayList<Location> locations = new ArrayList<>();

    public ArrayList<Location> getLocations() {
        return locations;
    }

    public void addLocation(Location location) {
        locations.add(location);
    }

    public boolean updateLocation(String id, Location location) {
        for (int i = 0; i < locations.size(); i++) {
            if (locations.get(i).getId().equalsIgnoreCase(id)) {
                location.setId(id);
                locations.set(i, location);
                return true;
            }
        }
        return false;
    }

    public boolean deleteLocation(String id) {
        for (Location deleteLocation : locations) {
            if (deleteLocation.getId().equalsIgnoreCase(id)) {
                locations.remove(deleteLocation);
                return true;
            }
        }
        return false;
    }

    // دالة البحث حسب المنطقة
    public ArrayList<Location> getLocationsByRegion(String region) {
        ArrayList<Location> result = new ArrayList<>();
        for (Location location : locations) {
            if (location.getRegion().equalsIgnoreCase(region)) {
                result.add(location);
            }
        }
        return result;
    }

    // دالة البحث حسب المدينة
    public ArrayList<Location> getLocationsByCity(String city) {
        ArrayList<Location> result = new ArrayList<>();
        for (Location location : locations) {
            if (location.getCity().equalsIgnoreCase(city)) {
                result.add(location);
            }
        }
        return result;
    }
}
