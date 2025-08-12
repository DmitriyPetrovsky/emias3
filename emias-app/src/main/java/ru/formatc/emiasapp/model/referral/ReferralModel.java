package ru.formatc.emiasapp.model.referral;

import lombok.Data;
import java.util.List;

@Data
public class ReferralModel {
    private Payload payload;

    @Data
    public static class Payload {
        private ArInfo arInfo;

        @Data
        public static class ArInfo {
            private Referrals referrals;
            private Assignments assignments;
            private int count;

            @Data
            public static class Referrals {
                private List<Item> items;

                @Data
                public static class Item {
                    private long id;
                    private String number;
                    private String comment;
                    private String startTime;
                    private String endTime;
                    private String type;
                    private long lpuId;
                    private String lpuName;
                    private String lpuType;
                    private ToLdp toLdp;
                    private ToDoctor toDoctor;
                    private Diagnosis diagnosis;
                    private IssuedDoctor issuedDoctor;
                    private int countActiveAppointment;
                    private int countAppointmentWithReceptionFact;

                    @Data
                    public static class ToLdp {
                        private long ldpTypeId;
                        private String ldpTypeName;
                        private int countAssignmentProcedures;
                    }

                    @Data
                    public static class ToDoctor {
                        private int specialityId;
                        private String specialityName;
                        private int receptionTypeId;
                    }

                    @Data
                    public static class Diagnosis {
                        private String code;
                        private String name;
                    }

                    @Data
                    public static class IssuedDoctor {
                        private long jobExecutionId;
                        private String fio;
                        private String snils;
                        private int specialityId;
                        private String specialityName;
                    }
                }
            }

            @Data
            public static class Assignments {
                private List<Object> items;
            }
        }
    }
}
