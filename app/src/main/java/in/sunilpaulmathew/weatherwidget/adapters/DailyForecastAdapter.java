package in.sunilpaulmathew.weatherwidget.adapters;

import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.textview.MaterialTextView;

import java.util.Calendar;
import java.util.List;

import in.sunilpaulmathew.weatherwidget.R;
import in.sunilpaulmathew.weatherwidget.serializable.ForecastItems;
import in.sunilpaulmathew.weatherwidget.utils.Weather;

/*
 * Created by sunilpaulmathew <sunil.kde@gmail.com> on April 23, 2023
 */
public class DailyForecastAdapter extends RecyclerView.Adapter<DailyForecastAdapter.ViewHolder> {

    private final List<ForecastItems> mData;

    private final OnItemClickListener mClickListener;

    public DailyForecastAdapter(List<ForecastItems> data, OnItemClickListener clickListener) {
        this.mData = data;
        this.mClickListener = clickListener;
    }

    @NonNull
    @Override
    public DailyForecastAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View rowItem = LayoutInflater.from(parent.getContext()).inflate(R.layout.rv_forecast_daily, parent, false);
        return new ViewHolder(rowItem);
    }

    @Override
    public void onBindViewHolder(@NonNull DailyForecastAdapter.ViewHolder holder, int position) {
        ForecastItems forecastItems = this.mData.get(position);
        Context context = holder.itemView.getContext();
        holder.mStatusIcon.setImageDrawable(forecastItems.getWeatherIcon(forecastItems.getDayOrNight(), context));
        holder.mDay.setText(Weather.getFormattedDay(Calendar.getInstance().get(Calendar.DAY_OF_WEEK) + position));
        holder.mDate.setText(position == 0 ? holder.mDate.getContext().getString(R.string.today) : forecastItems.getDate());
        holder.mDate.setTypeface(null, position == 0 ? Typeface.BOLD_ITALIC : Typeface.BOLD);
        holder.mTemperature.setText(forecastItems.getDailyTemp());
        holder.mTemperature.setTextColor(forecastItems.getAccentColor(false, context));
        holder.mTemperatureUnit.setText(Weather.getTemperatureUnit(context));
        holder.mUVIndex.setText(forecastItems.getUVIndex(context));
        holder.mWeatherStatus.setText(forecastItems.getWeatherStatus(context));
    }

    @Override
    public int getItemCount() {
        return this.mData.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        private final AppCompatImageButton mStatusIcon;
        private final MaterialTextView mDate, mDay, mUVIndex, mTemperature, mTemperatureUnit, mWeatherStatus;

        public ViewHolder(View view) {
            super(view);
            view.setOnClickListener(this);
            this.mStatusIcon = view.findViewById(R.id.weather_button);
            this.mDay = view.findViewById(R.id.day);
            this.mDate = view.findViewById(R.id.date);
            this.mUVIndex = view.findViewById(R.id.uv_index);
            this.mTemperature = view.findViewById(R.id.temperature_status);
            this.mWeatherStatus = view.findViewById(R.id.weather_status);
            this.mTemperatureUnit = view.findViewById(R.id.temperature_unit);
        }

        @Override
        public void onClick(View view) {
            mClickListener.onItemClick(getBindingAdapterPosition(), view);
        }
    }

    public interface OnItemClickListener {
        void onItemClick(int position, View v);
    }

}