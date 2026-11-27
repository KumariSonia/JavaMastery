package DesignPatterns;

import java.util.ArrayList;
import java.util.List;

interface Observer {
	void update(int temprature);
}

interface Subject {
	void addObserver(Observer o);

	void removeObserver(Observer o);

	void notifyObservers();
}

class WeatherStation implements Subject {
	private int temprature;
	private List<Observer> observers = new ArrayList<>();

	public void setTemprature(int temprature) {
		this.temprature = temprature;
		notifyObservers();
	}

	@Override
	public void addObserver(Observer o) {
		// TODO Auto-generated method stub
		observers.add(o);
	}

	@Override
	public void removeObserver(Observer o) {
		// TODO Auto-generated method stub
		observers.remove(o);
	}

	@Override
	public void notifyObservers() {
		// TODO Auto-generated method stub
		for (Observer o : observers) {
			o.update(temprature);
		}

	}
}

class PhoneDisplay implements Observer {

	@Override
	public void update(int temprature) {
		// TODO Auto-generated method stub
		System.out.println("Phone Display: temprature updated to " + temprature);
	}

}

class TvDisplay implements Observer {

	@Override
	public void update(int temprature) {
		// TODO Auto-generated method stub
		// TODO Auto-generated method stub
		System.out.println("Tv Display: temprature updated to " + temprature);
	}

}

public class ObserverPatternDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WeatherStation w = new WeatherStation();
		PhoneDisplay p = new PhoneDisplay();
		TvDisplay t = new TvDisplay();

		w.addObserver(p);
		w.addObserver(t);

		w.setTemprature(25);
		w.setTemprature(30);
	
	}

}
