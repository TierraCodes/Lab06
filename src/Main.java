void main() {
    System.out.println("Hello World!");
    double[] sound = StdAudio.read("./assets/cardinal_trim.wav");
    StdAudio.play(sound);
    StdAudio.drain();
}
