import com.fasterxml.jackson.annotation.JsonProperty;

public class CatFact {

    private final String text;
    private final Integer upvotes;

    public CatFact(
            @JsonProperty("text") String text,
            @JsonProperty("upvotes") Integer upvotes
    ) {
        this.text = text;
        this.upvotes = upvotes;
    }

    public Integer getUpvotes() {
        return upvotes;
    }

    @Override
    public String toString() {
        return "CatFact: " +
                "\n  text=" + text +
                "\n  upvotes=" + upvotes;
    }
}