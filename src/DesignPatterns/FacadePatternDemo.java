package DesignPatterns;

class DVDPlayer {
	public void on() {
		System.out.println("DVD player ON");
	}

	public void off() {
		System.out.println("DVD player OFF");
	}

	public void play(String movie) {
		System.out.println("Playing movie " + movie);

	}
}

class Projector {
	public void on() {
		System.out.println("Projector ON");
	}

	public void off() {
		System.out.println("Projector OFF");
	}

	public void wideScreenMode() {
		System.out.println("Projector in wide screen mode");
	}
}

class SoundSystem {
	public void on() {
		System.out.println("Sound system ON");
	}

	public void off() {
		System.out.println("Sound system OFF");
	}

	public void setVolume(int level) {
		System.out.println("Volume set to " + level);
	}
}

class HomeTheaterFacade {
	private DVDPlayer dvdPlayer;
	private Projector projector;
	private SoundSystem soundSystem;

	public HomeTheaterFacade(DVDPlayer dvdPlayer, Projector projector, SoundSystem soundSystem) {
		super();
		this.dvdPlayer = dvdPlayer;
		this.projector = projector;
		this.soundSystem = soundSystem;
	}

	public void watchMovie(String movie) {
		System.out.println("Get ready to watch movie..");

		projector.on();
		projector.wideScreenMode();
		soundSystem.on();
		soundSystem.setVolume(10);
		dvdPlayer.on();
		dvdPlayer.play(movie);
	}

	public void stopMovie() {
		System.out.println("Stoping movie..");
		dvdPlayer.off();
		soundSystem.off();
		projector.off();
	}

}

public class FacadePatternDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		DVDPlayer dvdPlayer = new DVDPlayer();
		SoundSystem soundSystem = new SoundSystem();
		Projector projector = new Projector();

		HomeTheaterFacade homeTheater = new HomeTheaterFacade(dvdPlayer, projector, soundSystem);
		homeTheater.watchMovie("Jab we met");
		homeTheater.stopMovie();

	}

}
