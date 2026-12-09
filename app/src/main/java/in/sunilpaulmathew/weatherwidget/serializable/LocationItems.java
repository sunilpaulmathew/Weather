package in.sunilpaulmathew.weatherwidget.serializable;

import java.io.Serializable;

/*
 * Created by sunilpaulmathew <sunil.kde@gmail.com> on April 23, 2023
 */
public class LocationItems implements Serializable {

    private final String mAdmin1, mAdmin3, mCity, mCountry, mLatitude, mLongitude;

    public LocationItems(String city, String country, String admin1, String admin3, String latitude, String longitude) {
        this.mCity = city;
        this.mCountry = country;
        this.mAdmin1 = admin1;
        this.mAdmin3 = admin3;
        this.mLatitude = latitude;
        this.mLongitude = longitude;
    }

    public String getCity() {
        return mCity;
    }

    public String getLocation() {
        StringBuilder sb = new StringBuilder();
        sb.append(mCity).append(", ");
        if (mAdmin3 != null) {
            sb.append(mAdmin3).append(", ");
        }
        if (mAdmin1 != null) {
            sb.append(mAdmin1).append(", ");
        }
        sb.append(mCountry);
        return sb.toString().trim();
    }

    public String getLatitude() {
        return mLatitude;
    }

    public String getLongitude() {
        return mLongitude;
    }

}