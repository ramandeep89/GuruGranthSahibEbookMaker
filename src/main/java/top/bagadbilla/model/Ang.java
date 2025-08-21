package top.bagadbilla.model;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.io.Serializable;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Ang(
        Source source,
        int count,
        Navigation navigation,
        List<Page> page

) implements Serializable {
    public record Bdb(
            String gurmukhi,
            String unicode
    ) implements Serializable {
    }

    public record En(
            String bdb,
            String ms,
            String ssk
    ) implements Serializable {
    }

    public record Es(
            String sn
    ) implements Serializable {
    }

    public record Ft(
            String gurmukhi,
            String unicode
    ) implements Serializable {
    }

    public record Hi(
            String ss,
            String sts
    ) implements Serializable {
    }

    public record Igurbani(
            int p,
            String t
    ) implements Serializable {
    }

    public record Larivaar(
            String gurmukhi,
            String unicode
    ) implements Serializable {
    }

    public record Ms(
            String gurmukhi,
            String unicode
    ) implements Serializable {
    }

    public record Navigation(
            Integer previous,
            Integer next
    ) implements Serializable {
    }

    public record Page(
            int verseId,
            int shabadId,
            Verse verse,
            Larivaar larivaar,
            Translation translation,
            Transliteration transliteration,
            int pageNo,
            int lineNo,
            String updated,
            Visraam visraam,
            Writer writer,
            Raag raag
    ) implements Serializable {
    }

    public record Pu(
            Ss ss,
            Ft ft,
            Bdb bdb,
            Ms ms
    ) implements Serializable {
    }

    public record Raag(
            int raagId,
            String gurmukhi,
            String unicode,
            String english,
            String raagWithPage
    ) implements Serializable {
    }

    public record Source(
            String sourceId,
            String gurmukhi,
            String unicode,
            String english,
            int pageNo
    ) implements Serializable {
    }

    public record Ss(
            String gurmukhi,
            String unicode
    ) implements Serializable {
    }

    public record Sttm(
            int p,
            String t
    ) implements Serializable {
    }

    public record Sttm2(
            int p,
            String t
    ) implements Serializable {
    }

    public record Translation(
            En en,
            Pu pu,
            Es es,
            Hi hi
    ) implements Serializable {
    }

    public record Transliteration(
            String english,
            String hindi,
            String en,
            String hi,
            String ipa,
            String ur
    ) implements Serializable {
    }

    public record Verse(
            String gurmukhi,
            String unicode
    ) implements Serializable {
    }

    public record Visraam(
            List<Sttm> sttm,
            List<Igurbani> igurbani,
            List<Sttm2> sttm2
    ) implements Serializable {
    }

    public record Writer(
            int writerId,
            String gurmukhi,
            Object unicode,
            String english
    ) implements Serializable {
    }

}
