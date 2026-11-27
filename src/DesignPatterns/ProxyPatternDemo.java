package DesignPatterns;

interface Video {
	void play();
}

class RealVideo implements Video {
	private String fileName;

	public RealVideo(String fileName) {
		this.fileName = fileName;
		loadVideoFromDisk();
	}

	private void loadVideoFromDisk() {
		// TODO Auto-generated method stub
		System.out.println("Loading video from Disk " + fileName);
	}

	@Override
	public void play() {
		// TODO Auto-generated method stub
		System.out.println("Playing video " + fileName);
	}

}

class VideoProxy implements Video {
	private String fileName;
	private RealVideo realVideo;

	public VideoProxy(String fileName) {
		this.fileName = fileName;
	}

	@Override
	public void play() {
		// TODO Auto-generated method stub
		if (realVideo == null) {
			realVideo = new RealVideo(fileName);
		}
		realVideo.play();
	}
}

public class ProxyPatternDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Video v = new VideoProxy("movie.mp4");

		System.out.println("First call:");
		v.play();

		System.out.println("Second call:");
		v.play();

	}

}
