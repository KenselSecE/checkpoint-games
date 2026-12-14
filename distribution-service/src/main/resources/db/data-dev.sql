INSERT INTO distribution_centres (name, city, province, address, capacity, active) VALUES
                                                                                       ('Toronto Central Hub', 'Toronto', 'Ontario', '100 King St W', 5000, true),
                                                                                       ('Vancouver West Depot', 'Vancouver', 'British Columbia', '250 Granville St', 3000, true),
                                                                                       ('Montreal East Warehouse', 'Montreal', 'Quebec', '75 Rue Sherbrooke', 2500, true),
                                                                                       ('Calgary Overflow Depot', 'Calgary', 'Alberta', '12 Macleod Trail', 1000, false);

INSERT INTO inventory (product_id, centre_id, quantity, last_updated) VALUES
                                                                          (1, 1, 120, CURRENT_TIMESTAMP),
                                                                          (1, 2, 60, CURRENT_TIMESTAMP),
                                                                          (2, 1, 90, CURRENT_TIMESTAMP),
                                                                          (3, 3, 40, CURRENT_TIMESTAMP),
                                                                          (4, 1, 200, CURRENT_TIMESTAMP),
                                                                          (5, 2, 15, CURRENT_TIMESTAMP),
                                                                          (6, 3, 75, CURRENT_TIMESTAMP);