package org.example.javabootcampday25lab7.Service;

import org.example.javabootcampday25lab7.Model.Institute;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class InstituteService {

    ArrayList<Institute> institutes = new ArrayList<>();

    public ArrayList<Institute> getInstitutes() {
        return institutes;
    }

    public void addInstitute(Institute institute) {
        institutes.add(institute);
    }

    public boolean updateInstitute(String id, Institute institute) {
        for (Institute updateInstitute : institutes) {
            if (updateInstitute.getId().equalsIgnoreCase(id)) {
                updateInstitute.setName(institute.getName());
                updateInstitute.setDuration(institute.getDuration());
                updateInstitute.setAccommodation(institute.isAccommodation());
                updateInstitute.setParking(institute.isParking());
                updateInstitute.setClinic(institute.isClinic());
                updateInstitute.setRestaurant(institute.isRestaurant());
                updateInstitute.setCoffee(institute.isCoffee());
                updateInstitute.setOutdoorSpace(institute.isOutdoorSpace());
                updateInstitute.setPrayerRoom(institute.isPrayerRoom());
                return true;
            }
        }
        return false;
    }

    public boolean deleteInstitute(String id) {
        for (Institute deleteInstitute : institutes) {
            if (deleteInstitute.getId().equalsIgnoreCase(id)) {
                institutes.remove(deleteInstitute);
                return true;
            }
        }
        return false;
    }


    public ArrayList<Institute> getInstitutesWithOutdoorSpace() {
        ArrayList<Institute> result = new ArrayList<>();
        for (Institute institute : institutes) {
            if (institute.isOutdoorSpace()) {
                result.add(institute);
            }
        }
        return result;
    }


    public Institute getInstituteDetails(String id) {
        for (Institute institute : institutes) {
            if (institute.getId().equalsIgnoreCase(id)) {
                return institute;
            }
        }
        return null;
    }


    public ArrayList<Institute> getInstitutesWithPrayerRoom() {
        ArrayList<Institute> result = new ArrayList<>();
        for (Institute institute : institutes) {
            if (institute.isPrayerRoom()) {
                result.add(institute);
            }
        }
        return result;
    }
    public ArrayList<Institute> getInstitutesWithRestaurant() {
        ArrayList<Institute> result = new ArrayList<>();
        for (Institute institute : institutes) {
            if (institute.isRestaurant()) {
                result.add(institute);
            }
        }
        return result;
    }

    public ArrayList<Institute> getInstitutesWithParking() {
        ArrayList<Institute> result = new ArrayList<>();
        for (Institute institute : institutes) {
            if (institute.isParking()) {
                result.add(institute);
            }
        }
        return result;
    }







}
