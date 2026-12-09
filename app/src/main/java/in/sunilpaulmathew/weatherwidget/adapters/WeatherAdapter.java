package in.sunilpaulmathew.weatherwidget.adapters;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textview.MaterialTextView;

import java.util.ArrayList;
import java.util.List;

import in.sunilpaulmathew.weatherwidget.R;
import in.sunilpaulmathew.weatherwidget.activities.InitializeActivity;
import in.sunilpaulmathew.weatherwidget.activities.SettingsActivity;
import in.sunilpaulmathew.weatherwidget.dialogs.AboutDialog;
import in.sunilpaulmathew.weatherwidget.dialogs.DailyForecastDialog;
import in.sunilpaulmathew.weatherwidget.dialogs.HourlyForecastDialog;
import in.sunilpaulmathew.weatherwidget.dialogs.MenuDialog;
import in.sunilpaulmathew.weatherwidget.serializable.MenuItems;
import in.sunilpaulmathew.weatherwidget.utils.Utils;
import in.sunilpaulmathew.weatherwidget.utils.Weather;
import in.sunilpaulmathew.weatherwidget.serializable.WeatherItems;

/*
 * Created by sunilpaulmathew <sunil.kde@gmail.com> on April 23, 2023
 */
public class WeatherAdapter extends RecyclerView.Adapter<WeatherAdapter.ViewHolder> {

    private final Activity mActivity;
    private final List<WeatherItems> mData;

    public WeatherAdapter(List<WeatherItems> data, Activity activity) {
        this.mData = data;
        this.mActivity = activity;
    }

    @NonNull
    @Override
    public WeatherAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View rowItem = LayoutInflater.from(parent.getContext()).inflate(R.layout.rv_weather, parent, false);
        return new ViewHolder(rowItem);
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onBindViewHolder(@NonNull WeatherAdapter.ViewHolder holder, int position) {
        WeatherItems weatherItems = this.mData.get(position);
        Context context = holder.itemView.getContext();
        if (weatherItems.isSuccess()) {
            holder.mStatusIcon.setImageDrawable(weatherItems.getWeatherIcon());
            if (weatherItems.getCity() != null) {
                if (weatherItems.getCity().contains(",")) {
                    holder.mLocation.setText(weatherItems.getCity().split(",")[0]);
                } else {
                    holder.mLocation.setText(weatherItems.getCity());
                }
                holder.mLocation.setTextColor(weatherItems.getAccentColor(context));
                holder.mTimeZone.setText(weatherItems.getTimeZone());
            } else {
                holder.mLocation.setVisibility(View.GONE);
                holder.mTimeZone.setVisibility(View.GONE);
            }
            holder.mPrecipitation.setText(weatherItems.getPrecipitation(context));
            holder.mSunrise.setText(weatherItems.getSunriseTime());
            holder.mSunrise.setTextColor(weatherItems.getAccentColor(context));
            holder.mSunset.setText(weatherItems.getSunsetTime());
            holder.mSunset.setTextColor(weatherItems.getAccentColor(context));
            holder.mTemperature.setText(weatherItems.getTemperatureStatus());
            holder.mTemperature.setTextColor(weatherItems.getAccentColor(context));
            holder.mTempUnit.setText(Weather.getTemperatureUnit(context));
            holder.mTempApparent.setText(weatherItems.getApparentTemperature());
            holder.mWeatherStatus.setText(weatherItems.getWeatherStatus());
            holder.mWindSpeed.setText(weatherItems.getWindSpeed());
            holder.mAirPressure.setText(weatherItems.getAirPressure());
            holder.mHumidity.setText(weatherItems.getHumidity());
            holder.mVisibility.setText(weatherItems.getVisibility());
            holder.mRecyclerViewDaily.setLayoutManager(new LinearLayoutManager(context, Utils.isLandscapeMode(context) ? LinearLayoutManager.HORIZONTAL : LinearLayoutManager.VERTICAL, false));
            holder.mRecyclerViewDaily.addItemDecoration(new DividerItemDecoration(context, DividerItemDecoration.VERTICAL));

            holder.mRecyclerViewDaily.setAdapter(new DailyForecastAdapter(weatherItems.getDailyForecastItems(), (dailyPosition, view) ->
                    new DailyForecastDialog(weatherItems.getDailyForecastItems().get(dailyPosition), dailyPosition, context)));

            holder.mRecyclerViewHourly.setLayoutManager(new LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false));

            holder.mRecyclerViewHourly.setAdapter(new HourlyForecastAdapter(weatherItems.getHourlyForecastItems(),forecastItem ->
                    new HourlyForecastDialog(forecastItem, context)));

            holder.mMenu.setOnClickListener(v -> {
                Context viewContext = v.getContext();
                List<MenuItems> itemsList = new ArrayList<>();
                itemsList.add(new MenuItems(R.string.edit_location, R.drawable.ic_edit, 0));
                itemsList.add(new MenuItems(R.string.preferences, R.drawable.ic_settings, 1));
                itemsList.add(new MenuItems(R.string.about, R.drawable.ic_info, 2));

                new MenuDialog(itemsList, viewContext) {
                    @Override
                    public void onCommandSelected(int position) {
                        switch (position) {
                            case 0:
                                if (Utils.getBoolean("gpsAllowed", false, viewContext) && Utils.isGPSEnabled(viewContext)) {
                                    Utils.toast(viewContext.getString(R.string.edit_location_warning), viewContext).show();
                                } else {
                                    Intent initialize = new Intent(viewContext, InitializeActivity.class);
                                    initialize.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                                    viewContext.startActivity(initialize);
                                    mActivity.finish();
                                }
                                break;
                            case 1:
                                Intent settings = new Intent(viewContext, SettingsActivity.class);
                                viewContext.startActivity(settings);
                                break;
                            case 2:
                                new AboutDialog(viewContext);
                                break;
                        }
                    }
                };
            });
        } else {
            holder.mLocation.setText(context.getString(R.string.weather_status_failed));
            holder.mLocation.setTextColor(Utils.getColor(R.color.color_black, context));
            holder.mForecastTitleCard.setVisibility(View.GONE);
            holder.mSunrise.setVisibility(View.GONE);
            holder.mSunset.setVisibility(View.GONE);
            holder.mTemperature.setVisibility(View.GONE);
            holder.mTempApparent.setVisibility(View.GONE);
            holder.mTimeZone.setVisibility(View.GONE);
            holder.mWeatherStatus.setVisibility(View.GONE);
            holder.mTempUnit.setVisibility(View.GONE);
            holder.mWindSpeed.setVisibility(View.GONE);
            holder.mAirPressure.setVisibility(View.GONE);
            holder.mHumidity.setVisibility(View.GONE);
            holder.mVisibility.setVisibility(View.GONE);
            holder.mStatusIcon.setVisibility(View.GONE);
            holder.mSunriseIcon.setVisibility(View.GONE);
            holder.mMenu.setVisibility(View.GONE);
            holder.mRecyclerViewDaily.setVisibility(View.GONE);
            holder.mRecyclerViewHourly.setVisibility(View.GONE);
            holder.mPrecipitation.setVisibility(View.GONE);
        }
    }

    @Override
    public int getItemCount() {
        return this.mData.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        private final AppCompatImageButton mMenu, mStatusIcon, mSunriseIcon;
        private final MaterialCardView mForecastTitleCard;
        private final MaterialTextView mLocation, mPrecipitation, mSunrise, mSunset, mTemperature, mTempApparent, mTimeZone,
                mWeatherStatus, mTempUnit, mWindSpeed, mAirPressure, mHumidity, mVisibility;
        private final RecyclerView mRecyclerViewHourly, mRecyclerViewDaily;

        public ViewHolder(View view) {
            super(view);
            this.mMenu = view.findViewById(R.id.menu_button);
            this.mStatusIcon = view.findViewById(R.id.weather_button);
            this.mSunriseIcon = view.findViewById(R.id.sunrise_button);
            this.mForecastTitleCard = view.findViewById(R.id.forecast_title_card);
            this.mLocation = view.findViewById(R.id.location);
            this.mPrecipitation = view.findViewById(R.id.precipitation);
            this.mSunrise = view.findViewById(R.id.sunrise);
            this.mSunset = view.findViewById(R.id.sunset);
            this.mTemperature = view.findViewById(R.id.temperature_status);
            this.mTempApparent = view.findViewById(R.id.temperature_apparent);
            this.mTempUnit = view.findViewById(R.id.temperature_unit);
            this.mTimeZone = view.findViewById(R.id.time_zone);
            this.mWeatherStatus = view.findViewById(R.id.weather_status);
            this.mWindSpeed = view.findViewById(R.id.wind_speed);
            this.mAirPressure = view.findViewById(R.id.air_pressure);
            this.mHumidity = view.findViewById(R.id.humidity);
            this.mVisibility = view.findViewById(R.id.visibility);
            this.mRecyclerViewDaily = view.findViewById(R.id.recycler_view_daily);
            this.mRecyclerViewHourly = view.findViewById(R.id.recycler_view_hourly);
        }
    }

}