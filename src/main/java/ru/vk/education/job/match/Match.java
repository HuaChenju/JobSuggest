package ru.vk.education.job.match;

public class Match {

//    public static List<String> getBestMatches(User user, HashMap<String, Job> jobs ) {
//        List<String> bestMatches = new ArrayList<>();
//        // 0 - the BEST, 1 - secondBest
//        double[] matches = new double[2];
//        Arrays.fill(matches, -1);
//        for (String title : jobs.keySet()) {
//            double tmpMatch = getMatch(user, jobs.get(title));
//            if (tmpMatch > matches[0]) {
//                matches[1] = matches[0];
//                matches[0] = tmpMatch;
//                if (bestMatches.size() == 2) {
//                    bestMatches.set(1, bestMatches.get(0));
//                    bestMatches.set(0, title);
//                } else if (bestMatches.size() == 1) {
//                    bestMatches.add(bestMatches.get(0));
//                    bestMatches.set(0, title);
//                } else {
//                    bestMatches.add(title);
//                }
//            } else if (tmpMatch > matches[1]) {
//                matches[1] = tmpMatch;
//                if (bestMatches.size() == 2) {
//                    bestMatches.set(1, title);
//                } else if (bestMatches.size() == 1) {
//                    bestMatches.add(title);
//                }
//            }
//        }
//
//        if (matches[0] == -1) {
//            bestMatches =  null;
//        } else if (matches[1] == -1) {
//            bestMatches.remove(1);
//        }
//
//        return bestMatches;
//
//    }
//
//    private static double getMatch(User user, Job job) {
//        double match = 0;
//        for (String tag : job.getTags()) {
//            if (user.getSkills().contains(tag)) {
//                match++;
//            }
//        }
//
//        if (user.getExp() < job.getExp()) {
//            match /= 2;
//        }
//
//        return match;
//    }
//
//    public static List<String> getMatchesForUser(Users users, String name, HashMap<String, Job> jobs) {
//        User user = users.getUser(name);
//        List<String> listJobs = getBestMatches(user, jobs);
//
//        List<String> list = new ArrayList<>();
//        for (String title : listJobs) {
//            list.add(jobs.get(title).printJob());
//        }
//
//        return list;
//    }

}
