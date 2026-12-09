package dev.breno.labs.week03;

public class Version implements Comparable<Version> {

    private final int major;

    private final int minor;

    public Version(int major, int minor) {
        this.major = major;
        this.minor = minor;
    }


    @Override
    public int compareTo(Version object) {

        if(object.major != this.major) {
            return Integer.compare(this.major, object.major);
        }

        return Integer.compare(this.minor, object.minor);

    }
}
