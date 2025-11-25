package com.lawpocket.utils;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class CitationGenerator {
    
    public static class CitationData {
        public String caseName;
        public String volume;
        public String reporter;
        public String page;
        public String court;
        public String year;
        public String url;
        public String author;
        public String title;
        public String journal;
        public String publisher;
        
        public CitationData(String caseName, String volume, String reporter, String page, 
                           String court, String year, String url) {
            this.caseName = caseName;
            this.volume = volume;
            this.reporter = reporter;
            this.page = page;
            this.court = court;
            this.year = year;
            this.url = url;
        }
    }
    
    public enum CitationStyle {
        BLUEBOOK("Bluebook"),
        APA("APA"),
        MLA("MLA"),
        CHICAGO("Chicago"),
        OSCOLA("OSCOLA");
        
        private final String displayName;
        
        CitationStyle(String displayName) {
            this.displayName = displayName;
        }
        
        public String getDisplayName() {
            return displayName;
        }
    }
    
    public static String generateCitation(CitationData data, CitationStyle style) {
        switch (style) {
            case BLUEBOOK:
                return generateBluebookCitation(data);
            case APA:
                return generateAPACitation(data);
            case MLA:
                return generateMLACitation(data);
            case CHICAGO:
                return generateChicagoCitation(data);
            case OSCOLA:
                return generateOSCOLACitation(data);
            default:
                return generateBluebookCitation(data);
        }
    }
    
    private static String generateBluebookCitation(CitationData data) {
        StringBuilder citation = new StringBuilder();
        
        // Case name (italicized in practice)
        if (data.caseName != null && !data.caseName.isEmpty()) {
            citation.append(data.caseName);
        }
        
        // Volume, Reporter, Page
        if (data.volume != null && data.reporter != null && data.page != null) {
            citation.append(", ");
            citation.append(data.volume);
            citation.append(" ");
            citation.append(data.reporter);
            citation.append(" ");
            citation.append(data.page);
        }
        
        // Court
        if (data.court != null && !data.court.isEmpty()) {
            citation.append(" (");
            citation.append(data.court);
        }
        
        // Year
        if (data.year != null && !data.year.isEmpty()) {
            if (data.court != null && !data.court.isEmpty()) {
                citation.append(" ");
            } else {
                citation.append(" (");
            }
            citation.append(data.year);
            citation.append(")");
        }
        
        return citation.toString();
    }
    
    private static String generateAPACitation(CitationData data) {
        StringBuilder citation = new StringBuilder();
        
        // Case name v. Defendant, Year
        if (data.caseName != null && !data.caseName.isEmpty()) {
            citation.append(data.caseName);
        }
        
        if (data.year != null && !data.year.isEmpty()) {
            citation.append(" (");
            citation.append(data.year);
            citation.append(")");
        }
        
        // Reporter information
        if (data.volume != null && data.reporter != null && data.page != null) {
            citation.append(", ");
            citation.append(data.volume);
            citation.append(" ");
            citation.append(data.reporter);
            citation.append(", ");
            citation.append(data.page);
        }
        
        return citation.toString();
    }
    
    private static String generateMLACitation(CitationData data) {
        StringBuilder citation = new StringBuilder();
        
        // Case name
        if (data.caseName != null && !data.caseName.isEmpty()) {
            citation.append(data.caseName);
        }
        
        // Court and year
        if (data.court != null && !data.court.isEmpty()) {
            citation.append(". ");
            citation.append(data.court);
        }
        
        if (data.year != null && !data.year.isEmpty()) {
            citation.append(" ");
            citation.append(data.year);
        }
        
        // Reporter
        if (data.volume != null && data.reporter != null && data.page != null) {
            citation.append(". ");
            citation.append(data.volume);
            citation.append(" ");
            citation.append(data.reporter);
            citation.append(": ");
            citation.append(data.page);
            citation.append(". Print.");
        }
        
        return citation.toString();
    }
    
    private static String generateChicagoCitation(CitationData data) {
        StringBuilder citation = new StringBuilder();
        
        // Case name
        if (data.caseName != null && !data.caseName.isEmpty()) {
            citation.append(data.caseName);
        }
        
        // Reporter information
        if (data.volume != null && data.reporter != null && data.page != null) {
            citation.append(", ");
            citation.append(data.volume);
            citation.append(" ");
            citation.append(data.reporter);
            citation.append(" (");
            citation.append(data.page);
            citation.append(")");
        }
        
        // Court and year
        if (data.court != null && !data.court.isEmpty()) {
            citation.append(" (");
            citation.append(data.court);
        }
        
        if (data.year != null && !data.year.isEmpty()) {
            if (data.court != null && !data.court.isEmpty()) {
                citation.append(" ");
            } else {
                citation.append(" (");
            }
            citation.append(data.year);
            citation.append(")");
        }
        
        return citation.toString();
    }
    
    private static String generateOSCOLACitation(CitationData data) {
        StringBuilder citation = new StringBuilder();
        
        // Case name
        if (data.caseName != null && !data.caseName.isEmpty()) {
            citation.append(data.caseName);
        }
        
        // Year
        if (data.year != null && !data.year.isEmpty()) {
            citation.append(" [");
            citation.append(data.year);
            citation.append("]");
        }
        
        // Reporter
        if (data.volume != null && data.reporter != null && data.page != null) {
            citation.append(" ");
            citation.append(data.volume);
            citation.append(" ");
            citation.append(data.reporter);
            citation.append(" ");
            citation.append(data.page);
        }
        
        // Court
        if (data.court != null && !data.court.isEmpty()) {
            citation.append(" (");
            citation.append(data.court);
            citation.append(")");
        }
        
        return citation.toString();
    }
    
    public static String generateWebCitation(String url, String title, String accessDate, CitationStyle style) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        String today = dateFormat.format(new Date());
        
        switch (style) {
            case BLUEBOOK:
                return title + ", available at " + url + " (visited " + (accessDate != null ? accessDate : today) + ")";
            case APA:
                return title + ". Retrieved " + (accessDate != null ? accessDate : today) + ", from " + url;
            case MLA:
                return title + ". Web. " + (accessDate != null ? accessDate : today) + ". <" + url + ">.";
            case CHICAGO:
                return title + ". Last modified " + (accessDate != null ? accessDate : today) + ". Accessed " + today + ". " + url + ".";
            default:
                return title + ", " + url;
        }
    }
}
