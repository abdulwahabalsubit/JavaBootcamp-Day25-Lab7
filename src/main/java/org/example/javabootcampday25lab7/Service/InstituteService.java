package org.example.javabootcampday25lab7.Service;

import lombok.RequiredArgsConstructor;
import org.example.javabootcampday25lab7.Model.Institute;
import org.example.javabootcampday25lab7.Model.Location;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class InstituteService {
    private final LocationService locationService;
    ArrayList<Institute> institutes = new ArrayList<>();

    public ArrayList<Institute> getInstitutes() {
        return institutes;
    }

    public boolean addInstitute(Institute institute) {

        for (Location location : locationService.getLocations()) {
            if (location.getId().equalsIgnoreCase(institute.getLocationId())) {
                institutes.add(institute);
                return true;
            }
        }
        return false;
    }

    public String updateInstitute(String id, Institute institute) {
        boolean locationExists = false;
        for (Location location : locationService.getLocations()) {
            if (location.getId().equalsIgnoreCase(institute.getLocationId())) {
                locationExists = true;
                break;
            }
        }
        if (!locationExists) {
            return "location_not_found";
        }
        for (int i = 0; i < institutes.size(); i++) {
            if (institutes.get(i).getId().equalsIgnoreCase(id)) {
                institute.setId(id);
                institutes.set(i, institute);
                return "updated";
            }
        }
        return "institute_not_found";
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
    public ArrayList<Institute> getInstitutesByCity(String city) {
        ArrayList<Institute> result = new ArrayList<>();
        for (Location location : locationService.getLocations()) {
            if (location.getCity().equalsIgnoreCase(city)) {
                for (Institute institute : institutes) {
                    if (institute.getLocationId().equalsIgnoreCase(location.getId())) {
                        result.add(institute);
                    }
                }
            }
        }
        return result;
    }
//    ----------------------- Test ----------------------------------------
public String getAllInstitutesDetails() {
    StringBuilder details = new StringBuilder();
    for (Institute institute : institutes) {
        details.append("ID: ").append(institute.getId())
                .append(" | Name: ").append(institute.getName())
                .append(" | Location ID: ").append(institute.getLocationId())
                .append(" | Duration: ").append(institute.getDuration())
                .append(" | Accommodation: ").append(institute.isAccommodation())
                .append(" | Parking: ").append(institute.isParking())
                .append(" | Clinic: ").append(institute.isClinic())
                .append(" | Restaurant: ").append(institute.isRestaurant())
                .append(" | Coffee: ").append(institute.isCoffee())
                .append(" | Outdoor Space: ").append(institute.isOutdoorSpace())
                .append(" | Prayer Room: ").append(institute.isPrayerRoom())
                .append("\n============================================\n");
    }
    return details.toString();
}


    public boolean addRandomInstitutes(int count) {
        if (locationService.getLocations().isEmpty()) {
            return false;
        }
        Random random = new Random();
        String[] sampleNames = {
                "أكاديمية طويق",
                "معهد الإدارة العامة",
                "أكاديمية جدة التقنية",
                "معهد الرياض للتدريب",
                "الأكاديمية الرقمية"
        };

        for (int i = 1; i <= count; i++) {
            String id = String.valueOf(institutes.size() + 1);
            String name = sampleNames[random.nextInt(sampleNames.length)] + " " + id;
            int duration = random.nextInt(24) + 1;
            Location randomLocation = locationService.getLocations().get(random.nextInt(locationService.getLocations().size()));

            Institute randomInstitute = new Institute(
                    id, name, duration,
                    random.nextBoolean(), random.nextBoolean(), random.nextBoolean(),
                    random.nextBoolean(), random.nextBoolean(), random.nextBoolean(),
                    random.nextBoolean(), randomLocation.getId()
            );
            institutes.add(randomInstitute);
        }
        return true;
    }
}

