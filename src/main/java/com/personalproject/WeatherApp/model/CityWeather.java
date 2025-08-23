package com.personalproject.WeatherApp.model;

public class CityWeather {
	float temperature;
	int rain;
	int isDayOrNight;

	public CityWeather() {
		super();
		// TODO Auto-generated constructor stub
	}

	public CityWeather(float temperature, int rain, int isDayOrNight) {
		super();
		this.temperature = temperature;
		this.rain = rain;
		this.isDayOrNight = isDayOrNight;
	}

	public float getTemperature() {
		return temperature;
	}

	public void setTemperature(float temperature) {
		this.temperature = temperature;
	}

	public int getRain() {
		return rain;
	}

	public void setRain(int rain) {
		this.rain = rain;
	}

	public int getIsDayOrNight() {
		return isDayOrNight;
	}

	public void setIsDayOrNight(int isDayOrNight) {
		this.isDayOrNight = isDayOrNight;
	}

	@Override
	public String toString() {
		return "CityWeather [temperature=" + temperature + ", rain=" + rain + ", isDayOrNight=" + isDayOrNight + "]";
	}

}
