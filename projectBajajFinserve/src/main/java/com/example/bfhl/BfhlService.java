package com.example.bfhl;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class BfhlService {

    public ResponseDTO processData(RequestDTO request, String requestId) {

        long startTime = System.currentTimeMillis();

        List<String> data = request.getData();

        List<String> odd = new ArrayList<>();
        List<String> even = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> special = new ArrayList<>();

        Set<String> uniqueSet = new HashSet<>();

        int sum = 0;
        Integer max = null;
        Integer min = null;

        int validCount = 0;
        int invalidCount = 0;

        for (String item : data) {

            if (item == null || item.trim().isEmpty()) {
                invalidCount++;
                continue;
            }

            item = item.trim();
            uniqueSet.add(item);

            // ✅ PURE NUMBER
            if (item.matches("-?\\d+")) {

                int num = Integer.parseInt(item);
                sum += num;

                if (num % 2 == 0) even.add(item);
                else odd.add(item);

                max = (max == null) ? num : Math.max(max, num);
                min = (min == null) ? num : Math.min(min, num);

                validCount++;
            }

            // ✅ PURE ALPHABET
            else if (item.matches("[a-zA-Z]+")) {

                alphabets.add(item.toUpperCase());
                validCount++;
            }

            // ✅ MIXED VALUE (IMPORTANT FIX)
            else if (item.matches(".*[a-zA-Z].*")) {

                for (char c : item.toCharArray()) {
                    if (Character.isLetter(c)) {
                        alphabets.add(String.valueOf(Character.toUpperCase(c)));
                    }
                }

                validCount++;
            }

            // ✅ PURE SPECIAL CHARACTER
            else if (item.matches("[^a-zA-Z0-9]+")) {

                special.add(item);
                validCount++;
            }
        }

        ResponseDTO res = new ResponseDTO();

        res.setIs_success(true);
        res.setRequest_id(requestId);

        res.setOdd_numbers(odd);
        res.setEven_numbers(even);
        res.setAlphabets(alphabets);
        res.setSpecial_characters(special);

        // ✅ NO DECIMAL
        res.setSum(String.valueOf(sum));

        res.setLargest_number(max == null ? "" : String.valueOf(max));
        res.setSmallest_number(min == null ? "" : String.valueOf(min));

        res.setAlphabet_count(alphabets.size());
        res.setNumber_count(odd.size() + even.size());
        res.setSpecial_character_count(special.size());

        // ✅ FIX DUPLICATE LOGIC
        res.setContains_duplicates(uniqueSet.size() < (data.size() - invalidCount));

        long endTime = System.currentTimeMillis();
        res.setProcessing_time_ms(endTime - startTime);

        // ✅ SUMMARY
        Map<String, Integer> summary = new HashMap<>();
        summary.put("total_elements_received", data.size());
        summary.put("valid_elements_processed", validCount);
        summary.put("invalid_elements_ignored", invalidCount);

        res.setSummary(summary);

        return res;
    }
}