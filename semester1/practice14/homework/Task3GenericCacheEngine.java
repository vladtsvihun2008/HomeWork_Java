package semester1.practice14.homework;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

abstract class MediaAsset {
    private final String assetId;
    private final String title;
    private final double sizeMb;

    public MediaAsset(String assetId, String title, double sizeMb) {
        if (sizeMb <= 0) throw new IllegalArgumentException("Розмір файлу має бути додатним");
        this.assetId = Objects.requireNonNull(assetId);
        this.title = Objects.requireNonNull(title);
        this.sizeMb = sizeMb;
    }

    public String getAssetId() { return assetId; }
    public String getTitle() { return title; }
    public double getSizeMb() { return sizeMb; }
    public abstract String getMediaType();
    public abstract String getPlaybackInfo();
}

class VideoClip extends MediaAsset {
    private final String resolution;
    private final int durationSec;

    public VideoClip(String assetId, String title, double sizeMb, String resolution, int durationSec) {
        super(assetId, title, sizeMb);
        if (durationSec <= 0) throw new IllegalArgumentException("Тривалість має бути додатною");
        this.resolution = Objects.requireNonNull(resolution);
        this.durationSec = durationSec;
    }

    @Override
    public String getMediaType() { return "VIDEO"; }

    @Override
    public String getPlaybackInfo() { return resolution + ", " + durationSec + " сек"; }
}

class AudioTrack extends MediaAsset {
    private final int bitrateKbps;
    private final String artist;

    public AudioTrack(String assetId, String title, double sizeMb, int bitrateKbps, String artist) {
        super(assetId, title, sizeMb);
        if (bitrateKbps <= 0) throw new IllegalArgumentException("Бітрейт має бути додатним");
        this.bitrateKbps = bitrateKbps;
        this.artist = Objects.requireNonNull(artist);
    }

    @Override
    public String getMediaType() { return "AUDIO"; }

    @Override
    public String getPlaybackInfo() { return artist + ", " + bitrateKbps + " kbps"; }
}

class LruCache<K, V> extends LinkedHashMap<K, V> {
    private final int maxCapacity;
    private int hits;
    private int misses;
    private int evictions;

    public LruCache(int maxCapacity) {
        super(maxCapacity, 0.75f, true);
        if (maxCapacity <= 0) throw new IllegalArgumentException("Ємність кешу має бути додатною");
        this.maxCapacity = maxCapacity;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        if (size() > maxCapacity) {
            evictions++;
            System.out.println("  Витіснено: " + eldest.getKey());
            return true;
        }
        return false;
    }

    public V fetch(K key) {
        V value = super.get(key);
        if (value != null) hits++;
        else misses++;
        return value;
    }

    public int getHits() { return hits; }
    public int getMisses() { return misses; }
    public int getEvictions() { return evictions; }
    public int getMaxCapacity() { return maxCapacity; }

    public double getHitRate() {
        int total = hits + misses;
        return total == 0 ? 0.0 : (hits * 100.0) / total;
    }
}

public class Task3GenericCacheEngine {
    public static void main(String[] args) {
        LruCache<String, MediaAsset> cache = new LruCache<>(3);
        cache.put("VID-01", new VideoClip("VID-01", "Java Generics Lecture", 420.5, "1080p", 2700));
        cache.put("AUD-01", new AudioTrack("AUD-01", "Lo-Fi Coding Beats", 18.4, 320, "SynthWave Studio"));
        cache.put("VID-02", new VideoClip("VID-02", "Big-O Visualization", 315.0, "4K", 1450));

        System.out.println("Початкові ключі: " + cache.keySet());

        MediaAsset hit1 = cache.fetch("VID-01");
        System.out.println("HIT VID-01 -> " + hit1.getTitle() + ", порядок: " + cache.keySet());
        assert cache.keySet().toString().equals("[AUD-01, VID-02, VID-01]");

        MediaAsset miss1 = cache.fetch("UNKNOWN");
        System.out.println("MISS UNKNOWN -> " + miss1);
        assert miss1 == null;

        cache.put("AUD-02", new AudioTrack("AUD-02", "Tech Podcast Ep.14", 45.6, 192, "DevTalk UA"));
        System.out.println("Після AUD-02: " + cache.keySet());
        assert !cache.containsKey("AUD-01") && cache.getEvictions() == 1;

        MediaAsset hit2 = cache.fetch("VID-02");
        System.out.println("HIT VID-02 -> " + hit2.getTitle() + ", порядок: " + cache.keySet());

        cache.put("VID-03", new VideoClip("VID-03", "Map Internals Deep Dive", 510.0, "1080p", 3120));
        System.out.println("Після VID-03: " + cache.keySet());
        assert !cache.containsKey("VID-01") && cache.getEvictions() == 2;
        assert cache.keySet().toString().equals("[AUD-02, VID-02, VID-03]");

        System.out.println("\nСтан кешу:");
        double totalSizeMb = 0.0;
        int idx = 1;
        for (MediaAsset asset : cache.values()) {
            totalSizeMb += asset.getSizeMb();
            System.out.printf(Locale.US, "  %d. [%s] %s | %s (%s, %.1f МБ)%n",
                    idx++, asset.getMediaType(), asset.getAssetId(), asset.getTitle(),
                    asset.getPlaybackInfo(), asset.getSizeMb());
        }
        System.out.printf(Locale.US, "Разом: %.1f МБ (%d/%d)%n", totalSizeMb, cache.size(), cache.getMaxCapacity());
        System.out.printf(Locale.US, "Hits=%d, Misses=%d, HitRate=%.2f%%, Evictions=%d%n",
                cache.getHits(), cache.getMisses(), cache.getHitRate(), cache.getEvictions());

        assert Math.abs(totalSizeMb - 870.6) < 1e-6;
        assert cache.getHits() == 2 && cache.getMisses() == 1 && cache.getEvictions() == 2;
        assert Math.abs(cache.getHitRate() - (200.0 / 3.0)) < 1e-4;
    }
}
