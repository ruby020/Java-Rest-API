CREATE TABLE `customers` (
	`id` bigint NOT NULL AUTO_INCREMENT,
	`first_name` varchar(255) NULL,
	`last_name` varchar(255) NULL,
	`email` varchar(255) NULL,
	`phone` varchar(255) NULL,
	`city` varchar(255) NULL,
    CONSTRAINT pk_customers PRIMARY KEY (`id`)
);