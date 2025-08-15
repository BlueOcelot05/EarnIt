--
-- PostgreSQL database dump
--

-- Dumped from database version 10.23 (Ubuntu 10.23-0ubuntu0.18.04.2)
-- Dumped by pg_dump version 14.11 (Ubuntu 14.11-0ubuntu0.22.04.1)

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET client_encoding = 'LATIN1';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

--
-- Name: earnit; Type: SCHEMA; Schema: -; Owner: dab_di23242b_38
--

CREATE SCHEMA earnit;


ALTER SCHEMA earnit OWNER TO dab_di23242b_38;

--
-- Name: SCHEMA earnit; Type: COMMENT; Schema: -; Owner: dab_di23242b_38
--

COMMENT ON SCHEMA earnit IS 'secret';


--
-- Name: add_email_to_registered_student(); Type: FUNCTION; Schema: earnit; Owner: dab_di23242b_38
--

CREATE FUNCTION earnit.add_email_to_registered_student() RETURNS trigger
    LANGUAGE plpgsql
    AS $$BEGIN
    INSERT INTO "RegisteredStudent"(email) VALUES (NEW.email);
    RETURN NEW;
END;$$;


ALTER FUNCTION earnit.add_email_to_registered_student() OWNER TO dab_di23242b_38;

--
-- Name: delete_user_by_email(text); Type: FUNCTION; Schema: earnit; Owner: dab_di23242b_38
--

CREATE FUNCTION earnit.delete_user_by_email(target_email text) RETURNS void
    LANGUAGE plpgsql
    AS $_$
DECLARE
    r RECORD;
    table_name TEXT;
BEGIN
    -- Iterate through each table and column in the information schema
    FOR r IN (
        SELECT table_name
        FROM information_schema.columns
        WHERE column_name = 'email'
          AND table_schema = 'public'  -- Adjust schema if necessary
    ) LOOP
        table_name := quote_ident(r.table_name);
        
        -- Execute dynamic delete statement
        EXECUTE format('DELETE FROM %s WHERE email = $1', table_name)
        USING target_email;
    END LOOP;
    
    RAISE NOTICE 'Deleted email % from all tables', target_email;
END;
$_$;


ALTER FUNCTION earnit.delete_user_by_email(target_email text) OWNER TO dab_di23242b_38;

--
-- Name: delete_user_cascade(); Type: FUNCTION; Schema: earnit; Owner: dab_di23242b_38
--

CREATE FUNCTION earnit.delete_user_cascade() RETURNS trigger
    LANGUAGE plpgsql
    AS $$BEGIN
    -- Check if OLD.email is not null
    IF OLD.email IS NOT NULL THEN
        -- Delete from RegisteredStudent table
        DELETE FROM "RegisteredStudent" WHERE email = OLD.email;

        -- Delete from student table
        DELETE FROM student WHERE email = OLD.email;

        -- Delete from Earnings table
        DELETE FROM "Earnings" WHERE email = OLD.email;

        -- Delete from EmploymentForm table
        DELETE FROM "EmploymentForm" WHERE studentEmail = OLD.email;

        -- Delete from EntrepreneurForm table
        DELETE FROM "EntrepreneurForm" WHERE studentEmail = OLD.email;

        -- Delete from HistoryOfCompanyForm table
        DELETE FROM "HistoryOfCompanyForm" WHERE studentEmail = OLD.email;

        -- Delete from NatureOfCompanyForm table
        DELETE FROM "NatureOfCompanyForm" WHERE studentEmail = OLD.email;

        -- Delete from PartnerDetailsForm table
        DELETE FROM "PartnerDetailsForm" WHERE studentEmail = OLD.email;

        -- Delete from Reminder table
        DELETE FROM "Reminder" WHERE email = OLD.email;

        -- Delete from Signatures table
        DELETE FROM "Signatures" WHERE studentEmail = OLD.email;

        -- Delete from TaxAdvisorForm table
        DELETE FROM "TaxAdvisorForm" WHERE studentEmail = OLD.email;

        -- Delete from TaxFiling table
        DELETE FROM "TaxFiling" WHERE email = OLD.email;

        -- Add more DELETE statements here for additional tables as needed
    END IF;

    -- Proceed with deleting from user table
    RETURN OLD;
END;
$$;


ALTER FUNCTION earnit.delete_user_cascade() OWNER TO dab_di23242b_38;

--
-- Name: delete_user_related_data(); Type: FUNCTION; Schema: earnit; Owner: dab_di23242b_38
--

CREATE FUNCTION earnit.delete_user_related_data() RETURNS trigger
    LANGUAGE plpgsql
    AS $$BEGIN
    IF OLD.email IS NOT NULL THEN
        DELETE FROM "Earnings" WHERE email = OLD.email;
        DELETE FROM "EmploymentForm" WHERE "studentEmail"= OLD.email;
        DELETE FROM "EntrepreneurForm" WHERE studentemail= OLD.email;
        DELETE FROM "HistoryOfCompanyForm" WHERE "studentEmail"= OLD.email;
        DELETE FROM "NatureOfCompanyForm" WHERE "studentEmail"= OLD.email;
        DELETE FROM "PartnerDetailsForm" WHERE "studentEmail"= OLD.email;
        DELETE FROM "Reminder" WHERE email = OLD.email;
        DELETE FROM "Signatures" WHERE "studentEmail"= OLD.email;
        DELETE FROM "TaxAdvisorForm" WHERE "studentEmail"= OLD.email;
        DELETE FROM "WriteOff" WHERE email = OLD.email;
        DELETE FROM "TaxFiling" WHERE email = OLD.email;
        DELETE FROM "RegisteredStudent" WHERE email = OLD.email;
        DELETE FROM student WHERE email = OLD.email;

        -- Add more DELETE statements here for additional tables as needed
    END IF;

    RETURN OLD;
END;
$$;


ALTER FUNCTION earnit.delete_user_related_data() OWNER TO dab_di23242b_38;

--
-- Name: insert_student_function(); Type: FUNCTION; Schema: earnit; Owner: dab_di23242b_38
--

CREATE FUNCTION earnit.insert_student_function() RETURNS trigger
    LANGUAGE plpgsql
    AS $$BEGIN
    INSERT INTO student (email, name, surname) VALUES (NEW.email, NEW.name, NEW.surname);
    RETURN NEW;
END;
$$;


ALTER FUNCTION earnit.insert_student_function() OWNER TO dab_di23242b_38;

--
-- Name: populate_tax_table(); Type: FUNCTION; Schema: earnit; Owner: dab_di23242b_38
--

CREATE FUNCTION earnit.populate_tax_table() RETURNS void
    LANGUAGE plpgsql
    AS $$BEGIN
    -- Clear the table before populating it
    DELETE FROM "TaxFiling";

    -- Insert records for each quarter
  --  INSERT INTO "TaxFiling" ("taxid", "totalEarnings", "taxDue", "email", "submitted")
   -- SELECT 
     --   CONCAT('Q', q.quarter, '-2024') AS taxid,
    --    0.0 AS "totalEarnings",
    --    0.0 AS "taxDue",
    --    rs.email,
     --   FALSE AS submitted
 --   FROM 
  --      "RegisteredStudent" rs,
    --    (VALUES (1), (2), (3), (4)) q(quarter);
        
END;$$;


ALTER FUNCTION earnit.populate_tax_table() OWNER TO dab_di23242b_38;

--
-- Name: update_tax_filing(); Type: FUNCTION; Schema: earnit; Owner: dab_di23242b_38
--

CREATE FUNCTION earnit.update_tax_filing() RETURNS trigger
    LANGUAGE plpgsql
    AS $$
BEGIN
    -- Update the totalEarnings for the corresponding taxid
    UPDATE "earnit"."TaxFiling" t
    SET "totalEarnings" = (
        SELECT SUM("value")
        FROM "earnit"."Earnings" e
        WHERE t."taxid" = e."taxid" AND t."email" = e."email"
    )
    WHERE t."taxid" = NEW."taxid" AND t."email" = NEW."email";

    -- Update the taxDue based on the updated totalEarnings
    UPDATE "earnit"."TaxFiling"
    SET "taxDue" = "totalEarnings" * 0.21
    WHERE "taxid" = NEW."taxid" AND "email" = NEW."email";

    RETURN NEW;
END;
$$;


ALTER FUNCTION earnit.update_tax_filing() OWNER TO dab_di23242b_38;

--
-- Name: update_tax_filing_on_delete(); Type: FUNCTION; Schema: earnit; Owner: dab_di23242b_38
--

CREATE FUNCTION earnit.update_tax_filing_on_delete() RETURNS trigger
    LANGUAGE plpgsql
    AS $$
BEGIN
    -- Update the totalEarnings for the corresponding taxid
    UPDATE "earnit"."TaxFiling" t
    SET "totalEarnings" = (
        SELECT SUM("value")
        FROM "earnit"."Earnings" e
        WHERE t."taxid" = e."taxid" AND t."email" = e."email"
    )
    WHERE t."taxid" = OLD."taxid" AND t."email" = OLD."email";

    -- Update the taxDue based on the updated totalEarnings
    UPDATE "earnit"."TaxFiling"
    SET "taxDue" = "totalEarnings" * 0.21
    WHERE "taxid" = OLD."taxid" AND "email" = OLD."email";

    RETURN OLD;
END;
$$;


ALTER FUNCTION earnit.update_tax_filing_on_delete() OWNER TO dab_di23242b_38;

SET default_tablespace = '';

--
-- Name: Comment; Type: TABLE; Schema: earnit; Owner: dab_di23242b_38
--

CREATE TABLE earnit."Comment" (
    "commentId" integer NOT NULL,
    "commentText" text,
    "datePosted" date,
    "employmentFormId" text,
    "staffEmail" text
);


ALTER TABLE earnit."Comment" OWNER TO dab_di23242b_38;

--
-- Name: Earnings; Type: TABLE; Schema: earnit; Owner: dab_di23242b_38
--

CREATE TABLE earnit."Earnings" (
    "earningId" integer NOT NULL,
    date date,
    value double precision,
    email text NOT NULL,
    taxid text
);


ALTER TABLE earnit."Earnings" OWNER TO dab_di23242b_38;

--
-- Name: EmploymentForm; Type: TABLE; Schema: earnit; Owner: dab_di23242b_38
--

CREATE TABLE earnit."EmploymentForm" (
    "formId" integer NOT NULL,
    "businessName" text,
    "streetName" text,
    "postCode" text,
    city text,
    "houseNumber" integer,
    "startDate" date,
    "studentEmail" text,
    "staffEmail" text,
    adressuffix text,
    companyphone text,
    website text,
    approved boolean DEFAULT false,
    "submitDate" date
);


ALTER TABLE earnit."EmploymentForm" OWNER TO dab_di23242b_38;

--
-- Name: EntrepreneurForm; Type: TABLE; Schema: earnit; Owner: dab_di23242b_38
--

CREATE TABLE earnit."EntrepreneurForm" (
    id integer NOT NULL,
    name text,
    streetname text,
    housenum integer,
    suffix text,
    postalcode text,
    city text,
    birthdate date,
    bsn integer,
    studentemail text,
    staffemail text
);


ALTER TABLE earnit."EntrepreneurForm" OWNER TO dab_di23242b_38;

--
-- Name: HistoryOfCompanyForm; Type: TABLE; Schema: earnit; Owner: dab_di23242b_38
--

CREATE TABLE earnit."HistoryOfCompanyForm" (
    "formId" integer NOT NULL,
    "newlyStablished" boolean,
    vat text,
    "taxNumber" text,
    continuity boolean,
    "studentEmail" text,
    "staffEmail" text
);


ALTER TABLE earnit."HistoryOfCompanyForm" OWNER TO dab_di23242b_38;

--
-- Name: HistoryOfCompany_formId_seq; Type: SEQUENCE; Schema: earnit; Owner: dab_di23242b_38
--

CREATE SEQUENCE earnit."HistoryOfCompany_formId_seq"
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE earnit."HistoryOfCompany_formId_seq" OWNER TO dab_di23242b_38;

--
-- Name: HistoryOfCompany_formId_seq; Type: SEQUENCE OWNED BY; Schema: earnit; Owner: dab_di23242b_38
--

ALTER SEQUENCE earnit."HistoryOfCompany_formId_seq" OWNED BY earnit."HistoryOfCompanyForm"."formId";


--
-- Name: NatureOfCompanyForm; Type: TABLE; Schema: earnit; Owner: dab_di23242b_38
--

CREATE TABLE earnit."NatureOfCompanyForm" (
    "formId" integer NOT NULL,
    description text,
    "studentEmail" text,
    "staffEmail" text
);


ALTER TABLE earnit."NatureOfCompanyForm" OWNER TO dab_di23242b_38;

--
-- Name: PartnerDetailsForm; Type: TABLE; Schema: earnit; Owner: dab_di23242b_38
--

CREATE TABLE earnit."PartnerDetailsForm" (
    "formId" integer,
    name text,
    "streetName" text,
    "houseNumber" integer,
    suffix text,
    "postalCode" text,
    city text,
    "phoneNumber" text,
    "birthDate" date,
    bsn text,
    "studentEmail" text,
    "staffEmail" text
);


ALTER TABLE earnit."PartnerDetailsForm" OWNER TO dab_di23242b_38;

--
-- Name: RegisteredStudent; Type: TABLE; Schema: earnit; Owner: dab_di23242b_38
--

CREATE TABLE earnit."RegisteredStudent" (
    email text NOT NULL,
    bsn bigint DEFAULT 0,
    btw text DEFAULT 0,
    address text,
    postcode text,
    phonenumber text,
    house_num text,
    suffix text,
    city text
);


ALTER TABLE earnit."RegisteredStudent" OWNER TO dab_di23242b_38;

--
-- Name: RegisteredStudent_bsn_seq; Type: SEQUENCE; Schema: earnit; Owner: dab_di23242b_38
--

CREATE SEQUENCE earnit."RegisteredStudent_bsn_seq"
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE earnit."RegisteredStudent_bsn_seq" OWNER TO dab_di23242b_38;

--
-- Name: RegisteredStudent_bsn_seq; Type: SEQUENCE OWNED BY; Schema: earnit; Owner: dab_di23242b_38
--

ALTER SEQUENCE earnit."RegisteredStudent_bsn_seq" OWNED BY earnit."RegisteredStudent".bsn;


--
-- Name: RegisteredStudent_btw_seq; Type: SEQUENCE; Schema: earnit; Owner: dab_di23242b_38
--

CREATE SEQUENCE earnit."RegisteredStudent_btw_seq"
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE earnit."RegisteredStudent_btw_seq" OWNER TO dab_di23242b_38;

--
-- Name: RegisteredStudent_btw_seq; Type: SEQUENCE OWNED BY; Schema: earnit; Owner: dab_di23242b_38
--

ALTER SEQUENCE earnit."RegisteredStudent_btw_seq" OWNED BY earnit."RegisteredStudent".btw;


--
-- Name: Reminder; Type: TABLE; Schema: earnit; Owner: dab_di23242b_38
--

CREATE TABLE earnit."Reminder" (
    "reminderId" integer NOT NULL,
    "reminderDate" date,
    "reminderText" text,
    email text
);


ALTER TABLE earnit."Reminder" OWNER TO dab_di23242b_38;

--
-- Name: Signatures; Type: TABLE; Schema: earnit; Owner: dab_di23242b_38
--

CREATE TABLE earnit."Signatures" (
    "formId" integer NOT NULL,
    signature text,
    "studentEmail" text,
    "staffEmail" text
);


ALTER TABLE earnit."Signatures" OWNER TO dab_di23242b_38;

--
-- Name: Staff; Type: TABLE; Schema: earnit; Owner: dab_di23242b_38
--

CREATE TABLE earnit."Staff" (
    email text NOT NULL
);


ALTER TABLE earnit."Staff" OWNER TO dab_di23242b_38;

--
-- Name: TaxAdvisorForm; Type: TABLE; Schema: earnit; Owner: dab_di23242b_38
--

CREATE TABLE earnit."TaxAdvisorForm" (
    "formId" integer,
    name text,
    "contactName" text,
    "streetName" text,
    "houseNumber" integer,
    suffix text,
    "postalCode" text,
    city text,
    "phoneNumber" text,
    "regNumber" text,
    "studentEmail" text,
    "staffEmail" text
);


ALTER TABLE earnit."TaxAdvisorForm" OWNER TO dab_di23242b_38;

--
-- Name: TaxFiling; Type: TABLE; Schema: earnit; Owner: dab_di23242b_38
--

CREATE TABLE earnit."TaxFiling" (
    taxid text NOT NULL,
    "totalEarnings" double precision,
    "taxDue" double precision,
    email text NOT NULL,
    submitted boolean DEFAULT false NOT NULL
);


ALTER TABLE earnit."TaxFiling" OWNER TO dab_di23242b_38;

--
-- Name: User; Type: TABLE; Schema: earnit; Owner: dab_di23242b_38
--

CREATE TABLE earnit."User" (
    email text NOT NULL,
    password text NOT NULL,
    salt text,
    name text,
    surname text
);


ALTER TABLE earnit."User" OWNER TO dab_di23242b_38;

--
-- Name: User_email_seq; Type: SEQUENCE; Schema: earnit; Owner: dab_di23242b_38
--

CREATE SEQUENCE earnit."User_email_seq"
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE earnit."User_email_seq" OWNER TO dab_di23242b_38;

--
-- Name: User_email_seq; Type: SEQUENCE OWNED BY; Schema: earnit; Owner: dab_di23242b_38
--

ALTER SEQUENCE earnit."User_email_seq" OWNED BY earnit."User".email;


--
-- Name: User_password_seq; Type: SEQUENCE; Schema: earnit; Owner: dab_di23242b_38
--

CREATE SEQUENCE earnit."User_password_seq"
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE earnit."User_password_seq" OWNER TO dab_di23242b_38;

--
-- Name: User_password_seq; Type: SEQUENCE OWNED BY; Schema: earnit; Owner: dab_di23242b_38
--

ALTER SEQUENCE earnit."User_password_seq" OWNED BY earnit."User".password;


--
-- Name: VatForm; Type: TABLE; Schema: earnit; Owner: dab_di23242b_38
--

CREATE TABLE earnit."VatForm" (
    "formId" integer NOT NULL,
    turnover text,
    costs text,
    "supplyEU" boolean,
    clients integer,
    "vatAddress" text,
    "streetName" text,
    "houseNumber" integer,
    suffix text,
    "postalCode" text,
    city text,
    staff boolean,
    "studentEmail" text,
    "staffEmail" text
);


ALTER TABLE earnit."VatForm" OWNER TO dab_di23242b_38;

--
-- Name: WriteOff; Type: TABLE; Schema: earnit; Owner: dab_di23242b_38
--

CREATE TABLE earnit."WriteOff" (
    "writeOffId" integer NOT NULL,
    "writeOffValue" double precision NOT NULL,
    taxid text NOT NULL,
    date date,
    email text NOT NULL,
    "writeOffDescription" text
);


ALTER TABLE earnit."WriteOff" OWNER TO dab_di23242b_38;

--
-- Name: WriteOff_email_seq; Type: SEQUENCE; Schema: earnit; Owner: dab_di23242b_38
--

CREATE SEQUENCE earnit."WriteOff_email_seq"
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE earnit."WriteOff_email_seq" OWNER TO dab_di23242b_38;

--
-- Name: WriteOff_email_seq; Type: SEQUENCE OWNED BY; Schema: earnit; Owner: dab_di23242b_38
--

ALTER SEQUENCE earnit."WriteOff_email_seq" OWNED BY earnit."WriteOff".email;


--
-- Name: comment_id_seq; Type: SEQUENCE; Schema: earnit; Owner: dab_di23242b_38
--

CREATE SEQUENCE earnit.comment_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE earnit.comment_id_seq OWNER TO dab_di23242b_38;

--
-- Name: comment_id_seq; Type: SEQUENCE OWNED BY; Schema: earnit; Owner: dab_di23242b_38
--

ALTER SEQUENCE earnit.comment_id_seq OWNED BY earnit."Comment"."commentId";


--
-- Name: pdf_files; Type: TABLE; Schema: earnit; Owner: dab_di23242b_38
--

CREATE TABLE earnit.pdf_files (
    id integer NOT NULL,
    email character varying(255) NOT NULL,
    pdf bytea NOT NULL,
    created_at timestamp without time zone DEFAULT CURRENT_TIMESTAMP
);


ALTER TABLE earnit.pdf_files OWNER TO dab_di23242b_38;

--
-- Name: pdf_files_id_seq; Type: SEQUENCE; Schema: earnit; Owner: dab_di23242b_38
--

CREATE SEQUENCE earnit.pdf_files_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE earnit.pdf_files_id_seq OWNER TO dab_di23242b_38;

--
-- Name: pdf_files_id_seq; Type: SEQUENCE OWNED BY; Schema: earnit; Owner: dab_di23242b_38
--

ALTER SEQUENCE earnit.pdf_files_id_seq OWNED BY earnit.pdf_files.id;


--
-- Name: student; Type: TABLE; Schema: earnit; Owner: dab_di23242b_38
--

CREATE TABLE earnit.student (
    email text NOT NULL,
    name text,
    surname text
);


ALTER TABLE earnit.student OWNER TO dab_di23242b_38;

--
-- Name: Comment commentId; Type: DEFAULT; Schema: earnit; Owner: dab_di23242b_38
--

ALTER TABLE ONLY earnit."Comment" ALTER COLUMN "commentId" SET DEFAULT nextval('earnit.comment_id_seq'::regclass);


--
-- Name: User email; Type: DEFAULT; Schema: earnit; Owner: dab_di23242b_38
--

ALTER TABLE ONLY earnit."User" ALTER COLUMN email SET DEFAULT nextval('earnit."User_email_seq"'::regclass);


--
-- Name: User password; Type: DEFAULT; Schema: earnit; Owner: dab_di23242b_38
--

ALTER TABLE ONLY earnit."User" ALTER COLUMN password SET DEFAULT nextval('earnit."User_password_seq"'::regclass);


--
-- Name: WriteOff email; Type: DEFAULT; Schema: earnit; Owner: dab_di23242b_38
--

ALTER TABLE ONLY earnit."WriteOff" ALTER COLUMN email SET DEFAULT nextval('earnit."WriteOff_email_seq"'::regclass);


--
-- Name: pdf_files id; Type: DEFAULT; Schema: earnit; Owner: dab_di23242b_38
--

ALTER TABLE ONLY earnit.pdf_files ALTER COLUMN id SET DEFAULT nextval('earnit.pdf_files_id_seq'::regclass);


--
-- Data for Name: Comment; Type: TABLE DATA; Schema: earnit; Owner: dab_di23242b_38
--

INSERT INTO earnit."Comment" VALUES (1, 'roufa kavli', NULL, '3', 'staff@gmail.com');
INSERT INTO earnit."Comment" VALUES (2, 'roufa kavli', '2024-06-29', '3', 'staff@gmail.com');
INSERT INTO earnit."Comment" VALUES (3, 'roufa kavli', '2024-06-29', '3', 'staff@gmail.com');
INSERT INTO earnit."Comment" VALUES (4, 'this shit looks ass', '2024-06-29', '4', 'staff@gmail.com');
INSERT INTO earnit."Comment" VALUES (5, 'this shit looks ass', '2024-06-29', '4', 'staff@gmail.com');
INSERT INTO earnit."Comment" VALUES (6, 'i will touch adomas', '2024-06-29', '1', 'staff@gmail.com');
INSERT INTO earnit."Comment" VALUES (7, 'lkkjkjhkj', '2024-06-29', '3', 'staff@gmail.com');
INSERT INTO earnit."Comment" VALUES (8, 'mkjnkjmasklda', '2024-06-29', '4', 'staff@gmail.com');


--
-- Data for Name: Earnings; Type: TABLE DATA; Schema: earnit; Owner: dab_di23242b_38
--

INSERT INTO earnit."Earnings" VALUES (19, '2024-06-28', 12193, 'ugachjsasjdadk@gmail.com', 'Q2-2024');
INSERT INTO earnit."Earnings" VALUES (20, '2024-06-11', 8493853, 'mmmmmmmmmm@gmail.com', 'Q2-2024');
INSERT INTO earnit."Earnings" VALUES (21, '2024-06-11', 800000, 'mmmmmmmmmm@gmail.com', 'Q2-2024');
INSERT INTO earnit."Earnings" VALUES (22, '2026-05-11', 800000, 'mmmmmmmmmm@gmail.com', 'Q2-2026');
INSERT INTO earnit."Earnings" VALUES (12, '2024-06-12', 1000, 's.v.naguine@student.utwente.nl', 'Q2-2024');
INSERT INTO earnit."Earnings" VALUES (31, '2024-06-28', 2000, 'somesjgklajl@gmail.com', 'Q2-2024');
INSERT INTO earnit."Earnings" VALUES (32, '2025-06-28', 2333, 'somesjgklajl@gmail.com', 'Q2-2025');
INSERT INTO earnit."Earnings" VALUES (33, '2024-06-26', 150000, 'shyamnaguine77@gmail.com', 'Q2-2024');
INSERT INTO earnit."Earnings" VALUES (34, '2024-01-10', 78897, 'pppppppppppas@gmail.com', 'Q1-2024');
INSERT INTO earnit."Earnings" VALUES (35, '2023-04-10', 78897, 'pppppppppppas@gmail.com', 'Q2-2023');
INSERT INTO earnit."Earnings" VALUES (36, '2023-06-10', 78897, 'pppppppppppas@gmail.com', 'Q2-2023');
INSERT INTO earnit."Earnings" VALUES (37, '2023-08-10', 78897, 'pppppppppppas@gmail.com', 'Q3-2023');
INSERT INTO earnit."Earnings" VALUES (39, '2023-11-10', 78897, 'pppppppppppas@gmail.com', 'Q4-2023');
INSERT INTO earnit."Earnings" VALUES (40, '2024-05-20', 48766, 'pppppppppppas@gmail.com', 'Q2-2024');
INSERT INTO earnit."Earnings" VALUES (42, '2023-07-11', 78977, 'pppppppppppas@gmail.com', 'Q3-2023');
INSERT INTO earnit."Earnings" VALUES (43, '2023-03-06', 78098, 'pppppppppppas@gmail.com', 'Q1-2023');
INSERT INTO earnit."Earnings" VALUES (44, '2024-06-19', 3345, 'pppppppppppas@gmail.com', 'Q2-2024');
INSERT INTO earnit."Earnings" VALUES (47, '2024-06-14', 3234, 'pppppppppppas@gmail.com', 'Q2-2024');
INSERT INTO earnit."Earnings" VALUES (48, '2024-06-14', 3234, 'pppppppppppas@gmail.com', 'Q2-2024');
INSERT INTO earnit."Earnings" VALUES (49, '2024-06-14', 3234, 'pppppppppppas@gmail.com', 'Q2-2024');
INSERT INTO earnit."Earnings" VALUES (50, '2024-08-24', 275.25, 'kolonos@gmail.com', 'Q3-2024');
INSERT INTO earnit."Earnings" VALUES (51, '2024-06-12', 45464, 'skafjlka@gmail.com', 'Q2-2024');


--
-- Data for Name: EmploymentForm; Type: TABLE DATA; Schema: earnit; Owner: dab_di23242b_38
--

INSERT INTO earnit."EmploymentForm" VALUES (1, 'Randomname', 'Streename', '42069GG', 'Enschede WHY NOT', 69, '0420-06-09', 'kolonos@gmail.com', 'staff@gmail.com', 'Y', '07namcartela', 'www.hltv.org', true, NULL);
INSERT INTO earnit."EmploymentForm" VALUES (3, 'shwbndx', 'sss', '7512C', 'Enschede', 240, '2024-06-03', 'shyamnaguine77@gmail.com', 'staff@gmail.com', 'a', '0821606011', '', true, '2024-06-28');
INSERT INTO earnit."EmploymentForm" VALUES (2, 'jkjslklfsd', 'jkjslklfsd', '32', 'jkjslklfsd', 32, '2024-06-26', 'oooooooooooooooooooooooo@gmai.com', 'staff@gmail.com', 'jkjslklfsd', '+29348934', 'www.ujafsjkashf.com', true, NULL);
INSERT INTO earnit."EmploymentForm" VALUES (4, 'TradeName', 'StreetName', '4141CC', 'ROTTERDAM', 41, '2311-12-31', 'hello@gmail.com', 'staff@gmail.com', 'B', '+4199944', '-', false, '2024-06-28');
INSERT INTO earnit."EmploymentForm" VALUES (5, 'Lithuania', 'anfajklfs', 'anfajklfs', 'anfajklfs', 234, '2024-06-06', 'asfaf@gmail.com', 'staff@gmail.com', 'b', '06532445', 'www.asfakf.com', false, '2024-06-29');


--
-- Data for Name: EntrepreneurForm; Type: TABLE DATA; Schema: earnit; Owner: dab_di23242b_38
--

INSERT INTO earnit."EntrepreneurForm" VALUES (1, 'RandomName', 'RandomStreet', 40, 'A', '414', 'ENSCHEDE', '0011-11-11', 123123, 'kolonos@gmail.com', 'staff@gmail.com');
INSERT INTO earnit."EntrepreneurForm" VALUES (2, 'ashfjsahfk', 'aksfjaskf', 24, 'b', '234', 'ajgklfa', '2024-06-27', 3893589, 'oooooooooooooooooooooooo@gmai.com', 'staff@gmail.com');
INSERT INTO earnit."EntrepreneurForm" VALUES (3, 'Shyam Naguine', 'xsna', 240, 'a', '7512 CN', 'Enschede', '2024-06-27', 123456789, 'shyamnaguine77@gmail.com', 'staff@gmail.com');
INSERT INTO earnit."EntrepreneurForm" VALUES (4, 'PersonalName', 'StreetNamee', 42, 'X', '1444EE', 'Flaviuscity', '0444-04-04', 313123123, 'hello@gmail.com', 'staff@gmail.com');


--
-- Data for Name: HistoryOfCompanyForm; Type: TABLE DATA; Schema: earnit; Owner: dab_di23242b_38
--

INSERT INTO earnit."HistoryOfCompanyForm" VALUES (1, true, '592919SB', '412400S', true, 'kolonos@gmail.com', 'staff@gmail.com');
INSERT INTO earnit."HistoryOfCompanyForm" VALUES (2, true, '83459', '2342', true, 'oooooooooooooooooooooooo@gmai.com', 'staff@gmail.com');
INSERT INTO earnit."HistoryOfCompanyForm" VALUES (3, true, '', '', false, 'shyamnaguine77@gmail.com', 'staff@gmail.com');
INSERT INTO earnit."HistoryOfCompanyForm" VALUES (4, true, '-', '-', true, 'hello@gmail.com', 'staff@gmail.com');
INSERT INTO earnit."HistoryOfCompanyForm" VALUES (5, true, 'DEDCEW', 'SASDSA', true, 'shyamnaguine77@gmail.com', 'staff@gmail.com');


--
-- Data for Name: NatureOfCompanyForm; Type: TABLE DATA; Schema: earnit; Owner: dab_di23242b_38
--

INSERT INTO earnit."NatureOfCompanyForm" VALUES (1, 'waeawdawd', NULL, 'staff@gmail.com');
INSERT INTO earnit."NatureOfCompanyForm" VALUES (2, 'waeawdawd', 'kolonos@gmail.com', 'staff@gmail.com');
INSERT INTO earnit."NatureOfCompanyForm" VALUES (3, 'Something. something. something.', 'oooooooooooooooooooooooo@gmai.com', 'staff@gmail.com');
INSERT INTO earnit."NatureOfCompanyForm" VALUES (4, 'Sell feet pics :)
', 'shyamnaguine77@gmail.com', 'staff@gmail.com');
INSERT INTO earnit."NatureOfCompanyForm" VALUES (5, 'HELHLEHLELEL. DAWDAWDAWDA. XASXASXASX. FAWFAWFAWF. AWWEWAEA. WLDALWDAWLD. DAWDAWDAWD.', 'hello@gmail.com', 'staff@gmail.com');
INSERT INTO earnit."NatureOfCompanyForm" VALUES (6, 'WSDXSD', 'shyamnaguine77@gmail.com', 'staff@gmail.com');


--
-- Data for Name: PartnerDetailsForm; Type: TABLE DATA; Schema: earnit; Owner: dab_di23242b_38
--

INSERT INTO earnit."PartnerDetailsForm" VALUES (1, '1', '1', 1, '1', '1', '1', '1', '0111-11-11', '1', 'kolonos@gmail.com', 'staff@gmail.com');


--
-- Data for Name: RegisteredStudent; Type: TABLE DATA; Schema: earnit; Owner: dab_di23242b_38
--

INSERT INTO earnit."RegisteredStudent" VALUES ('kolonos@gmail.com', 123456789, '987654321', 'UTwente', '7522CN', '+3164585235', NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('gggggggggggggg@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('pppppppppppppppppppppp@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('cccccccccccccccc@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('iiiiiiiiiiiiiiiiiiii@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('azazazsa@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('azazazsakkk@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('azazazsakkkk@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('azazazssakkksk@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('qqqqqqqqqqqqqqq@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('yyyyyyyyyyyyyyy@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('azazaz2ssakkksk@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('azaza3z2ssakkksk@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('azaza3z2ssaadadkkksk@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('eeeeeeeeee@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('agjahkgakgaklgj@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('myfriendisgay@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('aefhaefahkazsfk@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('rrrrrrrrrrrrrrrrrrrrrrrrrrrr@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('skafjlka@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('skafjldsvsdfdska@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('skafjlkdda@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('skafjlk232323a@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('adomaskhhun@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('shyamnaguine77@gmail.com', 123456781, '987653321', 'UTwente', '7522CN', '+3164385235', '43', 'b', 'Chernobyl');
INSERT INTO earnit."RegisteredStudent" VALUES ('adomaskun@gmail.com', 123456781, '0', 'UTwente', '7522CN', '+3164385235', '43', 'b', 'Chernobyl');
INSERT INTO earnit."RegisteredStudent" VALUES ('99999999@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('zazalover@gmail.com', 123456781, '0', 'zazalover', '2142114', '+3164385233', '43', 'b', 'zazalover');
INSERT INTO earnit."RegisteredStudent" VALUES ('skafjl2332ka@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('zzzzzzzzzzz@gmail.com', 322903234, '322903234', 'kalgjlakgkl', '234234', '+322903234', '234', 'b', 'jagkjagka');
INSERT INTO earnit."RegisteredStudent" VALUES ('98902jkjjfksaf@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('rgrgrskekhfaekh@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('aaaaaaaaaaaaaaaaaaaaa@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('s.v.naguine@student.utwente.nl', 123456789, '987654321', '123 Main St', '12345', '1234567890', '12', 'A', 'SampleCity');
INSERT INTO earnit."RegisteredStudent" VALUES ('wdajdajd@gmail.com', 123123123, '12323123', 'asdawda', 'wdwdw', '232131231', 'asdas2', '', 'qweqwe');
INSERT INTO earnit."RegisteredStudent" VALUES ('afkhafkhawfhawfkh@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('mmmmmmmmmmm@gmail.com', 234234, '234234', 'asfafafs', '234234', '+234234', '234234', 'b', 'asfafafs');
INSERT INTO earnit."RegisteredStudent" VALUES ('ffffffffffffffffff@gmail.com', 234234, '0', 'agalkg', '234234', '+3223', '3223', 'c', 'asgkaslgk');
INSERT INTO earnit."RegisteredStudent" VALUES ('lalalalalal@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('eeeeeeeeezzzzzzzz@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('vvvvvvvvvvvv@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('mmmmmmm@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('mmmmmmmmmm@gmail.com', 324234925, '324234925', 'SomeStreet', '23424', '+324234925', '23', 'b', 'Rotterdam');
INSERT INTO earnit."RegisteredStudent" VALUES ('arararar@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('wwwwwwww@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('a.puslys@student.utwente.nl', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('akgklajgklajgskl@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('zzzzzzzzzzzzz@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('vvvvvvv@gmail.com', 234234, '234234', 'jwlerjliwjtliweg', '234234', '+234234', '45', 'e', 'jlkdgjwkgj');
INSERT INTO earnit."RegisteredStudent" VALUES ('rrrrrrrrr@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('eeeeeeeeeeeeeeeeeeeeeee@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('wwwwwwwwwwwwwwww@gmail.com', 23492349, '23492349', 'ajhfjkafjkasf', '2349', '+23492349', '234', 'b', 'ajhfjkafjkasf');
INSERT INTO earnit."RegisteredStudent" VALUES ('pppppppp@gmail.com', 22392239, '22392239', 'somecity', '2239', '+22392239', '235', 'b', 'somecity');
INSERT INTO earnit."RegisteredStudent" VALUES ('kkkkkkkkkk@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('vvvvvvvvvvvvvvvvvv@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('beleza@gmail.com', 123456781, '987653321', 'UTwente', '7522CN', '+3164385235', '43', 'b', 'Chernobyl');
INSERT INTO earnit."RegisteredStudent" VALUES ('qqqq@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('ooooooo@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('pppppppppppa@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('pppppppppppas@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('asdasdsadasd@gmail.com', 2341, '1343', 'sakljfaklf', 'sakljfaklf', 'sakljfaklf', 'sakljfaklf', 'sakljfaklf', 'sakljfaklf');
INSERT INTO earnit."RegisteredStudent" VALUES ('ggggggggggg@gmail.com', 8190480, '8190480', 'ajsjfafajfklajsfkl', '23849', '23482349', '456', 'b', 'SomeCity');
INSERT INTO earnit."RegisteredStudent" VALUES ('awdawiudwd@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('ahfwafwafwah@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('cfkawhwdjkwdkja@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('ugachjsasjdadk@gmail.com', 99999999, '99999999', 'athens', '4548', '06993028112', '76', 'B', 'Athens');
INSERT INTO earnit."RegisteredStudent" VALUES ('oooooooooooooooooooooooo@gmai.com', 349583349, '0', 'asjfakfsla', 'asjfakfsla', '+349583349', '34', '23', 'asjfakfsla');
INSERT INTO earnit."RegisteredStudent" VALUES ('somesjgklajl@gmail.com', 7482379, '0', 'afjkhasfj', '87234', '+8723487234', '278', 'b', 'afjkhasfj');
INSERT INTO earnit."RegisteredStudent" VALUES ('samuultimate@gmail.com', 76497594, '97958795', 'amplianis ', '7676PB', '+306993028112', '25', 'B', 'athens');
INSERT INTO earnit."RegisteredStudent" VALUES ('afefesfeskjfaekhf@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('faejfjekfaekj@gmail.com', 12389123, '0', 'kolonos', '7689 PB', '+306993028112', '23', 'C', 'athens');
INSERT INTO earnit."RegisteredStudent" VALUES ('hello@gmail.com', 51515151, '0', 'Streename', '4122SB', '+31777777', '12', 'A', 'Enschede');
INSERT INTO earnit."RegisteredStudent" VALUES ('exampl3r@gmail.com', 0, '0', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO earnit."RegisteredStudent" VALUES ('asfaf@gmail.com', 8980890, '0', 'Marconistraat 52', '3029AK', '0658935607', '10', 'b', 'Rotterdam');


--
-- Data for Name: Reminder; Type: TABLE DATA; Schema: earnit; Owner: dab_di23242b_38
--

INSERT INTO earnit."Reminder" VALUES (1, '2024-06-27', 'Welcome! To set up your account, provide further details', 'azaza3z2ssakkksk@gmail.com');
INSERT INTO earnit."Reminder" VALUES (2, '2024-06-27', 'Welcome! To set up your account, provide further details', 'azaza3z2ssaadadkkksk@gmail.com');
INSERT INTO earnit."Reminder" VALUES (3, '2024-06-27', 'Welcome! To set up your account, provide further details', 'eeeeeeeeee@gmail.com');
INSERT INTO earnit."Reminder" VALUES (4, '2024-06-27', 'Welcome! To set up your account, provide further details', 'agjahkgakgaklgj@gmail.com');
INSERT INTO earnit."Reminder" VALUES (5, '2024-06-27', 'Welcome! To set up your account, provide further details', 'mmmmmmm@gmail.com');
INSERT INTO earnit."Reminder" VALUES (6, '2024-06-27', 'Welcome! To set up your account, provide further details', 'mmmmmmmmmm@gmail.com');
INSERT INTO earnit."Reminder" VALUES (7, '2024-06-28', 'Welcome! To set up your account, provide further details', 'arararar@gmail.com');
INSERT INTO earnit."Reminder" VALUES (8, '2024-06-28', 'Welcome! To set up your account, provide further details', 'wwwwwwww@gmail.com');
INSERT INTO earnit."Reminder" VALUES (9, '2024-06-28', 'Welcome! To set up your account, provide further details', 'a.puslys@student.utwente.nl');
INSERT INTO earnit."Reminder" VALUES (10, '2024-06-28', 'Welcome! To set up your account, provide further details', 'akgklajgklajgskl@gmail.com');
INSERT INTO earnit."Reminder" VALUES (11, '2024-06-28', 'Welcome! To set up your account, provide further details', 'zzzzzzzzzzzzz@gmail.com');
INSERT INTO earnit."Reminder" VALUES (12, '2024-06-28', 'Welcome! To set up your account, provide further details', 'vvvvvvv@gmail.com');
INSERT INTO earnit."Reminder" VALUES (13, '2024-06-28', 'Welcome! To set up your account, provide further details', 'rrrrrrrrr@gmail.com');
INSERT INTO earnit."Reminder" VALUES (14, '2024-06-28', 'Welcome! To set up your account, provide further details', 'eeeeeeeeeeeeeeeeeeeeeee@gmail.com');
INSERT INTO earnit."Reminder" VALUES (15, '2024-06-28', 'Welcome! To set up your account, provide further details', 'wwwwwwwwwwwwwwww@gmail.com');
INSERT INTO earnit."Reminder" VALUES (16, '2024-06-28', 'Welcome! To set up your account, provide further details', 'pppppppp@gmail.com');
INSERT INTO earnit."Reminder" VALUES (17, '2024-06-28', 'Welcome! To set up your account, provide further details', 'kkkkkkkkkk@gmail.com');
INSERT INTO earnit."Reminder" VALUES (18, '2024-06-28', 'Welcome! To set up your account, provide further details', 'vvvvvvvvvvvvvvvvvv@gmail.com');
INSERT INTO earnit."Reminder" VALUES (19, '2024-06-28', 'Welcome! To set up your account, provide further details', 'gggggggggggggg@gmail.com');
INSERT INTO earnit."Reminder" VALUES (20, '2024-06-28', 'Welcome! To set up your account, provide further details', 'pppppppppppppppppppppp@gmail.com');
INSERT INTO earnit."Reminder" VALUES (21, '2024-06-28', 'Welcome! To set up your account, provide further details', 'cccccccccccccccc@gmail.com');
INSERT INTO earnit."Reminder" VALUES (22, '2024-06-28', 'Welcome! To set up your account, provide further details', 'iiiiiiiiiiiiiiiiiiii@gmail.com');
INSERT INTO earnit."Reminder" VALUES (23, '2024-06-28', 'Welcome! To set up your account, provide further details', 'qqqqqqqqqqqqqqq@gmail.com');
INSERT INTO earnit."Reminder" VALUES (24, '2024-06-28', 'Welcome! To set up your account, provide further details', 'yyyyyyyyyyyyyyy@gmail.com');
INSERT INTO earnit."Reminder" VALUES (25, '2024-06-28', 'Welcome! To set up your account, provide further details', 'rrrrrrrrrrrrrrrrrrrrrrrrrrrr@gmail.com');
INSERT INTO earnit."Reminder" VALUES (26, '2024-06-28', 'Welcome! To set up your account, provide further details', 'aaaaaaaaaaaaaaaaaaaaa@gmail.com');
INSERT INTO earnit."Reminder" VALUES (27, '2024-06-28', 'Welcome! To set up your account, provide further details', 'qqqq@gmail.com');
INSERT INTO earnit."Reminder" VALUES (28, '2024-06-28', 'Welcome! To set up your account, provide further details', 'ooooooo@gmail.com');
INSERT INTO earnit."Reminder" VALUES (29, '2024-06-28', 'Welcome! To set up your account, provide further details', 'pppppppppppa@gmail.com');
INSERT INTO earnit."Reminder" VALUES (30, '2024-06-28', 'Welcome! To set up your account, provide further details', 'pppppppppppas@gmail.com');
INSERT INTO earnit."Reminder" VALUES (31, '2024-06-28', 'Welcome! To set up your account, provide further details', 'asdasdsadasd@gmail.com');
INSERT INTO earnit."Reminder" VALUES (32, '2024-06-28', 'Welcome! To set up your account, provide further details', 'ggggggggggg@gmail.com');
INSERT INTO earnit."Reminder" VALUES (33, '2024-06-28', 'Welcome! To set up your account, provide further details', 'awdawiudwd@gmail.com');
INSERT INTO earnit."Reminder" VALUES (34, '2024-06-28', 'Welcome! To set up your account, provide further details', 'ahfwafwafwah@gmail.com');
INSERT INTO earnit."Reminder" VALUES (35, '2024-06-28', 'Welcome! To set up your account, provide further details', 'cfkawhwdjkwdkja@gmail.com');
INSERT INTO earnit."Reminder" VALUES (36, '2024-06-28', 'Welcome! To set up your account, provide further details', 'ugachjsasjdadk@gmail.com');
INSERT INTO earnit."Reminder" VALUES (37, '2024-06-28', 'This is a test email sent at the exact scheduled time.', 's.v.naguine@student.utwente.nl');
INSERT INTO earnit."Reminder" VALUES (38, '2024-06-28', 'This is a test email sent at the exact scheduled time.', 's.v.naguine@student.utwente.nl');
INSERT INTO earnit."Reminder" VALUES (39, '2024-06-28', 'This is a test email sent at the exact scheduled time.', 'pppppppppppas@gmail.com');
INSERT INTO earnit."Reminder" VALUES (40, '2024-06-28', 'This is a test email sent at the exact scheduled time.', 'pppppppppppas@gmail.com');
INSERT INTO earnit."Reminder" VALUES (41, '2024-06-28', 'Welcome! To set up your account, provide further details', 'oooooooooooooooooooooooo@gmai.com');
INSERT INTO earnit."Reminder" VALUES (42, '2024-06-28', 'Welcome! To set up your account, provide further details', 'somesjgklajl@gmail.com');
INSERT INTO earnit."Reminder" VALUES (43, '2024-06-28', 'This is a test email sent at the exact scheduled time.', 'somesjgklajl@gmail.com');
INSERT INTO earnit."Reminder" VALUES (44, '2024-06-28', 'This is a test email sent at the exact scheduled time.', 'kolonos@gmail.com');
INSERT INTO earnit."Reminder" VALUES (45, '2024-06-28', 'This is a test email sent at the exact scheduled time.', 'kolonos@gmail.com');
INSERT INTO earnit."Reminder" VALUES (46, '2024-06-28', 'This is a test email sent at the exact scheduled time.', 'kolonos@gmail.com');
INSERT INTO earnit."Reminder" VALUES (47, '2024-06-28', 'This is a test email sent at the exact scheduled time.', 'kolonos@gmail.com');
INSERT INTO earnit."Reminder" VALUES (48, '2024-06-28', 'This is a test email sent at the exact scheduled time.', 'kolonos@gmail.com');
INSERT INTO earnit."Reminder" VALUES (49, '2024-06-28', 'Welcome! To set up your account, provide further details', 'samuultimate@gmail.com');
INSERT INTO earnit."Reminder" VALUES (50, '2024-06-28', 'Welcome! To set up your account, provide further details', 'afefesfeskjfaekhf@gmail.com');
INSERT INTO earnit."Reminder" VALUES (51, '2024-06-28', 'Welcome! To set up your account, provide further details', 'faejfjekfaekj@gmail.com');
INSERT INTO earnit."Reminder" VALUES (52, '2024-06-28', 'Welcome! To set up your account, provide further details', 'hello@gmail.com');
INSERT INTO earnit."Reminder" VALUES (53, '2024-06-29', 'Welcome! To set up your account, provide further details', 'exampl3r@gmail.com');
INSERT INTO earnit."Reminder" VALUES (54, '2024-06-29', 'Welcome! To set up your account, provide further details', 'asfaf@gmail.com');


--
-- Data for Name: Signatures; Type: TABLE DATA; Schema: earnit; Owner: dab_di23242b_38
--

INSERT INTO earnit."Signatures" VALUES (1, 'data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAtQAAADJCAYAAAAD+qWcAAAgAElEQVR4Xu2dC8xFWVXfxxcPeYmMFq06t4aWhxbBNFpb6NzaBqoFZog0ILXxKj6olMzY0DCkZvrhtLREUwcToPjAj7ZEG0uZKRp5pPZiJy3UtDDoUBKlXKpBW3SUMsUHyHT9h7OZNYt97t3nse89557fTna++9iPtX973+/8zzrr7PNZV5AgAAEIQAACEIAABCAAgd4EPqt3TSpCAAIQgAAEIAABCEAAAlcgqFkEEIAABCAAAQhAAAIQGEAAQT0AHlUhAAEIQAACEIAABCCAoGYNQAACEIAABCAAAQhAYAABBPUAeFSFAAQgAAEIQAACEIAAgpo1AAEIQAACEIAABCAAgQEEENQD4FEVAhCAAAQgAAEIQAACCGrWAAQgAAEIQAACEIAABAYQQFAPgEdVCEAAAhCAAAQgAAEIIKhZAxCAAAQgAAEIQAACEBhAAEE9AB5VIQABCEAAAhCAAAQggKBmDZwTgS+wwTzB8qrJD7O/+kxZ6feb/JHm77vt767JqpPqfk1TP9VVGdXV3w9aVr3tOYFjLBCAAAQgAAEI9CeAoO7PjpqnIyChKwGcRHASwHqfxPMxrEuC/O2N2L7lGJ3SBwQgAAEIQAAC0yKAoJ7WfGBNnsDaPr7G8rMs/04jpI8pnLvMy1ut8Hst32p526UiZSEAAQhAAAIQmCcBBPU8520JVktEJyGtUIySlEI65DlOrxWicZVlhXko6XUK5UghIvr845Y/z/KuKedDRUr6zpWRHRLWF30boB4EIAABCEAAAtMngKCe/hwtycK1DVZZ3uiciL7LPr+zyUk0p5jmFOOsv12TxPO+eqvGHv1VeIls1Osu6ZlWmJCQLsQoCwEIQAACEJgJAQT1TCbqjM2UMN1YbhPRO/vudY0YlYieUkrCWmNos9/b+1ftzXZKA8AWCEAAAhCAAASGE0BQD2dIC/0ISIxKhEpMx3hoiWgJz1dY1us+Xud+Vg2vJc/6tZavtqwx+qRxPLEZ0/CeaAECEIAABCAAgUkQQFBPYhoWZcTKRvuPLG/CqFO8scIipuaJ7jtBEtf/0bI/Ydjae3mqSRCAAAQgAAEInAkBBPWZTORMhnFhdl6XEZjff0YiOk6FTiA+ED58qb0XCxIEIAABCEAAAmdAAEF9BpM4gyFIVP6U5bWzdWuvz1lI+2lRCMgbwzxxk+IMFi4mQgACEIAABEoIIKhLKFFmCAGJSYnpFPagOGIJ6cshjc6w7uvN5uc6u2+z10+e4TgwGQIQgAAEIACBQABBzZKoRUACWvHDfvs7iWiJ6TndZDgWn01zYpHae5O9eMZYjdMOBCAAAQhAAAKnI4CgPh37c+15bQOLu3dIQH+H5SXvw3xh49fNmCnd3JxcnOs6YFwQgAAEIACBxRBAUC9mqqsPVEJaNxzqr9/V4r/a+2db3lW3YNodKOxl40zUyYXiqEkQgAAEIAABCMycAIJ65hM4EfMvGjHt46QlGLWP9LlsgTcUtW5KVDx5SuKiPalJEIAABCAAAQjMnACCeuYTOAHzrzcbfqSxQ6EdEtLaFm43AdumYoJONN5leeUMEp8/MxUDsQMCEIAABCAAgf4EENT92VHzUwJRQlGCkTjp9hXhTzpSKUI++AVBAAIQgAAEzoQAgvpMJvIEw5CIVhjDuulbu3foRjvSfQnknpaoEuxDzUqBAAQgAAEInAkBBPWZTOQJhuG9rlvrn8dpf+Yk5LYOVCl4nWDB0iUEIAABCECgFgEEdS2y593ujTY8xUmnJDEtkUi6L4F32tuvC1AUGiPvNLxYLRCAAAQgAIEzIYCgPpOJPPIw7rD+Htf0+Vr7+7wj9z+H7uSdvtNy/I3pRORiDgPAxsUQuMpGqvAt3SSr9Uno1mKmnoFCAAJjEUBQj0VyWe3oCYjrZshPt78/t6zhF41Wotk/yEWVOPkoQkehIxP4CesvnRTrCsrDj9w/3UEAAhCYPQEE9eyn8CQD8A8p4ea6z5yC3DZ5v23FHmt5iY9dP8kipdNiAi+ykj/UlL7L/j6kuCYFIQABCEDgHgIIahZCHwL+ISXs7vGZBHNPRdSj1xHTfVYbdWoT0AOH9JtOieNCbeK0DwEInB0B/nGe3ZQeZUBeMCKo74v8Z+3ts9xHO3utJyIipo+yNOmkB4G11VEYl5LWqWKpWa89QFIFAhBYLgEE9XLnfsjI9WREbZuXDsDa5YNHjH9KlEicpCRRIjG9GwKbuhCoTEB7pesBTSlJULNmK0OneQhA4LwIIKjPaz6PNZqVdfSB0Bmx1Fdc8TFj8sCGi3b4+BbL22NNCv1AoCcBxfz/nqvLNpg9QVINAhBYLgEE9XLnfujIfRx1ausV9iJ5roe2P8f6Grtu7tKNXVdbfs8cB4HNiyRwN4J6kfPOoCEAgZEIIKhHArnQZuLNd8LwDstvsay9bInDXOjCYNizIyAPtTzVStwXMbvpw2AIQODUBBDUp56B+fefE9VpVLc0B+fd/IfJCCBw1gR8/L9+twrhIkEAAhCAQCEBBHUhKIrtJfBm+/ape0ogrFlAEJg2gXijMQ93mfZ8YR0EIDAxAgjqiU3IjM1R/PA1ltd7xqAwEMVZ72Y8zimani7VE2IzxdmZh00XZqZ/sqcENetpHnOHlRCAwAQIIKgnMAlnZsLKxqMHRcjj1Zbksb7V8uWZjf0Uw9GWZ7pBVNxfalnCiASBrgTiw13Y6aMrQcpDAAKLJoCgXvT0Vx+8vNbXNWKvrTPtX618u+Vft3ybZTxj5VMTY9jZQ7icHSXvJRD3oubGRFYHBCAAgQ4EENQdYFG0N4ESYe0bl6DeWn57I7b1mpQn4G8mEzdiX1kpfQjEvai5MbEPRepAAAKLJYCgXuzUn2Tguqwsj/W6Y+9eYCsOm3QvAb/dmU48dKmeBIE+BPxa4uSsD0HqQAACiyWAoF7s1J984BLX8oqtLF/V/H2M/X2I5QcdsI4Y7Lygxqt48mU9awP09FP9HlMifGjW04nxEIDAMQkgqI9Jm75KCSieU1m7hkh470tL3zmE/YNLVxXlDhF4nxV4tCt0k72+8VAlvocABCAAgSuuQFCzCuZAQOJ63Qhs/c2lpQprf1PizsDIq0iCQB8Cd1ilx7mKP2Ovv7VPQ9SBAAQgsDQCCOqlzfh5jFc3OX67ZQntmBT2oL2ut+cx1IOjeImVeFlT6g/t7wMP1qAABPIE/ql9fIP76lziqF9lY/o7lv+z5Rdb1q5CJAhAAAKjEkBQj4qTxo5MQIJaNzluMv1KUL/O8uWRbTp2dz9gHerSfEpplw+FyuwsiwMJAiUE4k4fqjP3OOq4HaDGpKtZ2haQBAEIQGA0Agjq0VDS0IkJ7Nua75zDQSSc9WCXlJ5oL/xJht539chJWInn1zSNruzvXZYfbPkNlv/xieea7usR8Dt9qJfvsHxZr7vqLT/belDoSkw7+0APQprz2KrDowMIQKCcAIK6nBUl50FAAlM3M24y5r7VPvteyzqYnkta2UC0O0NK2jZPgjrdzPlMe60wmNIkIa1HUEtUt6X32hf/sGO7pf1T7rQE9IRTrYGU5r5zzNoGoht329Lcx3fa1ULvEIDApwkgqFkM50ygLdZaB1Fd8t2dweDjZXp5FOWRlijW0yflnVcs7KGkdlTHi6lDddRP6u9QWb6fB4GNmakbXVOaexz1ygbiTzhzs6B1rBPRkt/JPGYRKyEAgaMTQFAfHTkdnoCADqovsPyi0Pe5hIL4y/R9HhktMf0Wy1/Xc24kRrY961JtWgTOLY5a43mXZf0PUNKNuw/IIN/ZZwqPQlRPaz1iDQRmQwBBPZupwtCRCMRL2mp27jcpSTA8oeGjuNCLjqxutfLPyNSR505CQ/kTljeWr8yUm7sXsyOusy8eH/DS5yRtSpDib/45Ztw/s7wKRm7t/VSeNKoTAf3e9Nu6nBJMbIEABPIEENSsjCUS0IFU4Q06YKW0sxdzvUnJ70XdNSZUIR4SHDGpHYVzRI/dtU15MfRp7jevLfF30Dbmc4uj1lr1YR8pxMN7rhOLrb04taiWmP4ly3++MUr/m9hfnl8oBCZOAEE98QnCvKoE5NWVGE3eXXXWVZBWNbCw8QsrpxMEpS4H37WV1w4hOoD79Iv25lss77v87Z/QqLp4qQsnawbFdNLkd445h7n9ExvTZzfsP2Z/H2R5ZTkXX33q/wGRv8zW7/sHZ7B2MBECiyWAoF7s1DNwRyB6aSVK5aXS3zmkeAAu+V3H2NI0TgnlbywYdC7WFi91AbgZFDm3OGoh/6Dlr3Ds0/7aa/sstwvIKUX1RSOg/VL5v/bmYTNYO5gIgcUSKDnwLhYOA18UAYkIeaslTlOay812UQAlsbBvAnMH7Z1V6HJjlg81UV9/bPn+i1o15zvYc4ujjldU/G8791vQzJ7q0euRfVplXbfAPN/VycggMEECCOoJTgomnZRAPLjO5SB2t6N26CaynHdal/UlMhRfWppynkw9DOY9pQ1QbrIEYhz1zWbpnJ8uqBAWf7Icr6bEk8NTidiVddy2zd+h3/VkFxOGQWAJBBDUS5hlxtiVQBTVcwhl8Dt9XNqAZXNbysVo9jlxmGrYh+x6meXHNgD0fmdZu5mIzVRTsltz90eW32b5Dsu61P+RxnaNo1ZS/yn/dXv9Q66jrb0+9c16Q8YdPdQ5cfor1sFXh050oqkrPvvuJxhiV6yb+22mMlq7+37XY9pBWxCAQEcCCOqOwCi+GAJrG6mPrewjOI8Jy3sU5WVW6EZbit64IfGi8fJ0bOsJZkQXr/cYzP6TNfKklobG8LRKdGpculFMf/Ve7b5uwFhTe96LmhvCtulH4qpvuqpp49H29/Mtf7IZw772dCOf9nLfWZa4XDV/VUfj12eyrS2pT8UxnyrFdZo7SdY4VE5/fRry++g63jZPudoRe3b76EqU8hA4EgEE9ZFA080sCazN6rmIai+oJW4evod4vPw95GQhtuX7fr3Z8NzGjpK47jEWicTQ71pOOzrk2vywfaiH2EigdElq+3rLerS9BHAu/bZ9+GbLXTyJWme53Vb22fZb9uWXdjHeysp+nQR8r+UHdqxbUrztRE7MdMVA6SmWbytpbOQyPiRKTbetec1F7ibFIb+RLkNpi59WGx+1/NAujVEWAhA4HgEE9fFY09M8CcQDrB4I8ZIJDiVeKt4nYP2TFbV7gLyHfS9pR0G9s7aSF003KX5ew+rt9lcsa6eNdSAv36H0B1bgL1ku9Z6L0fss556yl+urxKuZBK4E576U5iZ6TkvWoupobVxneWU5tnGIU9fvc+vuQ9bIlzQNvdf+flXXRgeW17hjXPK+30fu4U+HTlIHmnhPdc2Nfps+6ffpRbSuPJWu2TFsog0IQKCQAIK6EBTFFk1gbaOfuqe61EaJi/dbTh5cvX5Uz9mVALjdst+ObGvvFWurfryI+R17/0U9++lSLcbKStRLPOe2HJNIKr0RU49ml3e1Szrkld93eV9hGL9s+QbLElCyVXP805YfaVkeV7XfFkahsvKkbyzXFtGJyc5e5HaJ+VH7/IVNof9nfx/cBeIIZcUiep0PzY2/JyGZUPteCl31UL8+ySv9EPfB0+31z43AhCYgAIGRCSCoRwZKc2dL4LtsZD/uRichtp3QaKN3q21HgCgubrIx3NhzHDmh8lJr66Jpz19m/7h9dr+e/ZRWW1nB6IlM85QTSKndQ3MpD3LuaZISuRK76lc5pn27MrS1qTa0rhRi0HbV4Nn23Tss58S02lVIx2NKobly6m/XZL1W1rpPAvgPm35TlVRGf2WLvPKqH1Ncm7WFaez/e+yD14QPDx371lY+ivCSqw49sH+6Sq5PrWcfN31orQ7pn7oQgMAAAof+qQxomqoQODsC0YNU6+D2eCOnsBJ5RS87UPShHKqXi+O9sM8VR5vSkNjQp1kjbwr2+W3zvKC+y8p5T1uHYRUXzV0yVyx5Eqb/wV63PbSm7VK65lzCKnp5X2mf/YBr+2/b638dLFW/ancXPldbuZvfVF4nJJq7NjF9CIZOXD43Y4dsSFniV68Va67dQ/5XUz7X58a+SyE0+l7iro9t3htfW5hGRj6WX9+Vxp/HeGaNe9+9CYfm5tD311oB/4RKlVdMvq5IpHTIs36oD76HAAQqEUBQVwJLs2dLIB70hopqiau15aubvwInEZeSPKCvsHxZQNR7YbdWXrbFFGOehxygZbf34sWnuXlBfYyHvhwS1GKRi4/V5zvL3hOYuEVe+vxmy7k9mXMhHJq3eGJzYZ/5kxq1KbGmchKbQ5IX1IpX1lUV2dBHBMuOyLTveo+/myHrrguf3MmLbop8ckEj1zfrxRetGcOcE9S+b/0v2Ld7T8GQKAIBCNQigKCuRZZ2z5nAxgbnvXYSGTrYdUk60EtUqa3o/cy1UyKsS3b68F7soQfotRnqBXX0PEZv6TFE1G+YTV/mAOb6vGjYR84xFCEnxi6tksR0TqCu7PMYcqI+vJdc73M7OQy5UuDHoXCQF1uWF1rj6SukfZv+REEedPHrk/zaO8ZDSjR/sl1C1ae2E6I4ptwJWk27DwnqIez7zBd1IACBDgQQ1B1gURQCjoBERfIySrTkLu23AZMHWuJ3vYfoJ+y7eOlexfcJL2+TykYhp379TU+X9j4XFlI60bLfC+ooVBRz6x9FfozYWYUxfKEbQJsAynkff9PqfbmrGwWO5vlQyEOcAzXnvbo50RRPREr5H6vcxjpKJ5DbZjx9+vbCfNew7NPOvjpak/pdfq1l7bHd9TcU21ao0oPch2+1108d2+imPc85dqErPNo3XNxIEIDABAkgqCc4KZg0GwJeIGzN6lyIRRyMDvhxz2EJNXmLdbCUZ1Ft6b0OsGm7s9SOyrbFcUaxFi/PRxE5VOBGgR7bi4K6pncv8Ylx0vv6zIV/6Ia+H2sai7xK5nhldaOX2nPRVnfyIPvUN4zimD8U71Xve9zQek7CXLaPccVCXmQx1+9C8xm90ZFRyRz6OvEE7Rfty79WCfw+D/XQq0mVTKZZCEAgEej7jxGCEIDApwjIQ7tuYOwTqDrw/6Dl77bs9zLWAV71dnuAxjjetn7iJeqftDa1S0NKMcZ3aDyoxu091N57Llv+p2Uv/ksvtQ9ZW1EkXzZ829qMu394L7VuDE0PJFH9Ek/yyspFQe1FvR4p7nc7KWlzCI+x6nquf8Ua1dMou6a4Psc4wdq3e0u0r+uVpFzIx1ihOTl2G/vQn3D4MnM46eq6HigPgbMigKA+q+lkMCcgoINu2rGh7YC9tjISJPLopqSyutnwosDmVdNHKrqzF/Lu5ZKPW46Xp7343+fpLjDpniIalxfU0eP4J/a9f2Lhpb0fEmJSYlcU1IcE61XWqHj6lGJVtTXd17svSm5mi157VU8nQJGXvpuLUPLi8l+Y3X+3ZDIyZbyne+gazO0y02aWPLwSw3Gu9w0j5zEew6ve1ufGvsgJ6m2zTnoipxoEIHAMAgjqY1Cmj3Mn4A+El42A0pgloKKQ1ufyUj7fssqWJoWC+AeoaJeC3COcvcduZ2W88PZiZoxLyFEA+P8nOWE5Rp+HeMUwjZI+Yx31IW5vsKxY3JTeaS/+4gEDNC+/FMokT2xOoM3pf3C64fPQSco+RPGEZ4hA/T7rSNsXxrS1D/Qgob9sWScC/82yHogiAd8lxXWxa9ZFlza6lN1Y4ZygnstJV5exUhYCZ0dgTv/Mzw4+AzorAl6sai9meSV1gNQB3adftTfy7uXE8D4gusT+JFfgzfb6mzIV9u30cbcrf9nYOGQSvOCIYiMnUo/xlLy1Dch7zbXPcpyD3Jhj6ID46KTAX1UoEeexf/WVBFENgbay9v+VZd18p4eXyO5aKYUeDfEsx5OKIesw8tQ2gS+wrHnqKp5zzC7sw3Tjsb4fMu6SOfl5K/TNoWC6WlJSnzIQgMAJCSCoTwifrs+KwMZGk7xLH7bX8THbW/tMB0f97ZNKQxmiCEhx0v6Svfof40D9KmsnXfrXuCQcU4rx2vr8GE9LVD//2/IXO1v+vr3OPenQz8Pa3nghngSZF+NxjLl5zHnmU9xtnMOS9vatFdl2u2V/5aKmN9ML2L6e5bgOdbXG31PQ5bfhQ5hUb+z45twVhb7jPjSu3AnoMfZuP2QX30MAAoUEENSFoCgGgQICEtJXhnISZhKvl5aHeM1KxVg8MCdBvbL+/c1ybTc2Fgzz00X+h71Kj7iOHnPvsfdtDr0RssS+GB7zf6zSnyqomHuIi6+mOTwUAx4Fo+qnkI/Y/s3NdwWmfUYR9aP21pnKY5ws5Wzya2jIDYW6WdWHIr3c3t/QEUI8cdFvS20O+Y1FE/bNZUdz9xZve9jQMa7ojDkO2oLAogkgqBc9/Qx+RAK5g+K2EWC7Efq5sDb85ee28IPoVUteOy+GZM4Y3rxfs3Ye1YztlqZNvV1b9t5eP/whQqwUo3Y3+c5QuMSzuM9uNXfZzOchO+LJRGITPx8yB20iLNlW68QlPZzFz/chHvH7t9gHT3EfvtpeKx66S4pit1Y4RjwJ2pmR/mSgi82xrE4K9JvWbzaXPmYf+j2wh/RFXQhAoDIBBHVlwDR/9gRWNkLFPj4ujFQ7XMhbPZbHbGNt+RuW2gTE2sp5MZs80bLTe6jHEFx6Kp92fFCSOJBnWMlfitclff9wl62996EhNRZITmyWCvm4rZ23r1RExnCX5D2VGPWpROTn+EhMpp1l2vjt7IuxhJ/vI83tEAF7YQ36k8NSrt6OHIP4IKMx1la0dQyusl3j31jW632pxpjG4EIbEIBAIICgZklAoD8BhVfogPsw14QeZpJiQscIq0hNx0vc+jx3sI3lkpBcWfmxBXWOXPSQ32qFrnEFa1yaj3ZEEaTvS0WbjwuP7YrfVxYsl1yogMStbnz0AqqvoNa68zHhGttvWY5b2Q3xgLcN05+s9LV/Y437k8Otve9zklU7hloMfsayThxTutNePKJgDeSKaO7XzdytMgW0TWPcRWaME9+e5lINAhDoQgBB3YUWZSHwKQI6MEoQxEu1O/tM4lEiUgfMIV68HGu/S4e+z92Apn69cPbxtL5+Lc+X3y1D45fAFxefaouEC+vMe0DVt2wo8dhumrnN8X+/fZhCXHLf+8/8fuD6XNu23dTwSOX6cog7vqgdjS96wN9tn+m7MZM/YSr1+sf+40lf39+JQkW0/WRKNR4LHlmrL3HVb6/06pP+X2jMb7L84MxkqJ1XWL45M4c1TorGXA+0BQEINAQQ1CwFCHQjsLbiEtOrUE03Vumx0jo4ei/emF7quLVb28HWhy2kvZOjiKnx24/evCTmY+xwrZvm0pRED64+LxVtOe9yardLrO8vWKW/4dbIZWODbEvph+3FP+i2/K54vJWXoEvzp63ivqppQzexfX5or68Xuc0sz6fU6x/bUhsxZKWPnXEfagnWZ3Tkeaj4xgp4b3oqn0TwrpnXtKuMdubwVyG0heba8qqlo619rhMTzanSsX8rh8bP9xCAQCGBGgfVwq4pBoHZEdCBUTcp+QOmDqw6IF660XjRoQNuiWe0BEapoPae6PR0P+9ZHNOmZLfGrHZT+ItuqPrTlsUn3tjVV4iVMFKZjeWcCCr9f9e2Q0mXkyOtlXhjph47/+NuEH08yDE+3O+uoisjUVDWYD1GHHWMM+9zkhVZ6DeoORo7XViD8YrH0D621oC80pofn+KYSk8Eh9pDfQhAYCCB0gPMwG6oDoHZE5BI08HOi+mdvdelX/2NyQuGvpf2Y5sxZjTn1Yse1iSovddWB/M+Mav7JjEKgW+zwq9vKlzYXy9IaosEf/LgbS71gmquc4K8tH7qs02Yp++7eLxVJ15l0GfygL6naTD3vb7KhQbtm8tD3/n57Moktb22F/6Eo8+aiKL8ZmtTJ7c1UrS3bx+6eqTfxfNaGshdIak5rr7joB4EIBAIIKhZEhA4TEACTQdvL6blXVTIxa6l+so+T7HMl/Z6DM+Zbjx7ZNNfmwDx/apo8oJe2Oskasf2WkYBu7W+vGDPCdxaMdwa81Ut81Iq/jTPMSRBO7k87fBSuU+JTbNu2qp1iY+VWJanX/ObUm4e41UMldVaSXHWHYeQLe7ns28ctRqOJxyl85OMimMdYksJl9wclNRLZfS70P+B3YFK8URBxfVI+65PV+1iG2UhAIGBBBDUAwFS/ewJ6CAqT1oU0xKMEir7khcMQwVk9Fy13YC1aoRKsisJb3+QvmwO7GNMnuwSH3FKKXpEc163sbz2bWOINwXqZORLOwx4a2Wv3jOm0qZyAjfVLRWQ4qd2NLd+XiXIZadPKpNO5Pzn6cSq1O595fx8Djk5i1c1upxgyL60J3aytWv9viwurOJ1lv3/hLa29PsTex8nfajftvnW70ptkSAAgQkSQFBPcFIwaTIEhohpDWJjOYUODPWeRaGkGwC/NUNKNkt8+aTfuRcvl/Z+DI+5DvwanzyWKbUJrCh+xg5DiCh8eMwf2JdPtawdG0qTxqYnQT7Ustrq6p32/UThmL4rPanIeSxvtkbawhva+hvzpr10opBO2Eq5+nLxysVr7cu2UIjYfm6dDz1p7TOGlVVSVtIOHne5RsRmZ/nQiXeuX7UZT4wkpktO5PuMgzoQgMBAAgjqgQCpfrYEJKDeYPl+boRdD2hjefJkQhQQbTfItQmN662NMUM+cmJa4kEiMScgYvz30BOMQwvP3wg5xIuqcfYRRNG+KB71/aEb8dT3v7SsLfd8urQ34rfPrngjaKpfKuIP8fWivdTTHtv0vw99l+L9D/Wt77WeZUNK+m2OvUVgiR01yzzHGv/p0EHX/0E17aNtCEDAEUBQsxwg8JkENvbRKy37Lcj6HshS2McQT54sjEK5TYy1CWqNKQmQnb2WCOqbJITUltpMSeOTyJd4zaUL+9DfmLjPw9rFrrUVvsbyyrJ2Tdg2lT9qf9OevxrkTQgAABQKSURBVIeEa5f+hpSNc/Mr1pi2wcsllRUvCXGfuqzDO6xifIKn5klzP/QkwZ8gDDk5+lmz5VlugKXi/N9bHX+i8W/t/d8aMjkTrZs7EdPc/RPL2naRBAEITIQAgnoiE4EZkyGQPLkSjSnpANb3pq4xPHmyY4iglkhZW07hJ0PFfdxjWe3FrQPjhEZhIOGtmNe+aWUVFce6sZzmKrUZvZelIq2vLaX1JJ5vD4Ul9iWStX/xn7OsGyo1V5rvmFTm0ZZ3hR2Ky4ctf24ov7X3Ch0YktS2wniUhpwcaax+t49S2+IDV85VUItvWwiPvqsdOjVkjVAXAosigKBe1HQz2AMENvZ93C5NHmYdtD7Yk96F1Uue2SEHPy9gZEqbII0CRWUlKFdBuPSNN83tdVxyM1i0XyKyzyV6tSOemit/0uOZ+F0+ut6M2HOai6tJ4F5ZXPregooD/07Lip3vkuKJWKq7bdZ1l7Zi2bGuvsTdPrQ2dLVDf3NJ8x5v0pzKVYghPPfVvWjWfa7MuY+9FlPahcCoBBDUo+KksRkT0EE67laxs8/aYoJLh+o9s21xz6VteeEh23JhG+tmHL5NldPNdck7ere9/krLaqNLyt0c12VM3v4uXnIJZF3O/5uWJRCjkFZbCve4DGN6tr1/h+W+J0Nd2JSWlf1x+7tDdTW+feE0h+pHj70vL+/y6yy3idd9baf1oHU0JIQoXr1IfepR7TdmDMjFhy9BVGrt6IT2KzJMNH86sdVckCAAgRMQQFCfADpdTpJAPKhLxMij3Edo+AH6doce9KOQyP1+19a5v4QuW5LY8bsGdLk5TQI2xkyr3ddYfn6H2YyXrg95ydWvxOCLLT8g04/mSEwvLev1XNLKDJWHNZ4Y5Ozf2ocS07uBg2u7STE1q376hIFoflR36O9kX1iDRL+EpATliyzrCZwxDbn6MxDt0asrvOqft/R6i33u7yU4unF0CIGlEkBQL3XmGXckEHehGCp+U/sSTWPEmqq96GnMiYict0/CVSnZodelgnptZSV2JGZ8kshp27atbXVF29psELO2sA61vbUsgXVpeU5COnLRfH57YPsRe68TnzRGCdWxxhjXeLSny9WGtjke8rnWh0Ja7t+xEa0D2b6kpN/jvisdWj/6H6a/JAhA4AgEENRHgEwXkyegg5Pfu1kCRl7dMYSMF9TyHg25EW9t9b33+Sft/XcFurHMJ+37z7Hs7VCVS8v7RIja0U1/EjkxSeRJzHflIxskFpNnNgq4fUL6TqunnR3kfRvqDZ3iglw1XHY9uJaOR3xzVxpS/Sl4eWXjL1t+VOGgtlZOv6mua7Gw+ckXy4VhJaPFps9Vh8kPGgMhMEUCCOopzgo2HZvAhXXot3QbKnyj/YpZVpIofMSAwUVRLHH9jaG9WEZfJ6GUHsaRquRiVLUThYTuxnISvr4LHaSHCBgvAPxVAPWnOViF8Ug8K8b30vJSRdOAJZOtum44i3XaVUQnKrrqMJUkG+W917poS3qIih7JfY4nWF3mQfOoE1+dAPvfz9j/x7rYRFkILI4AgnpxU86AMwS0E8Qj3edje+pS+0MFtUz0olgCM4Vz+GHFXROScNVBV5eJfdJNe/+m+UC7SHy15dz/BfU1RrzyxtpJO6m8017fYFlCeh3sQkjzUxUBXT3Sur3astbgzrKuHv2aZe0Vr/ekewmIlU5EdDKskKyln2ywNiBwNAII6qOhpqOJEohPI/t1s/PPjmyrF8FDf3Px5i2Jiygqoifae6reYuWf0mF8EjE6KI91cPYe9D+ydrUdnPeEjyXcOwyRohCAAAQgAIFhBIYe3If1Tm0InJ7AS8yElzkz5LH9hpHNSjeDtXmUu3QXvcxbqxzjJGNcpQS3hLeSxOtvWE5PEdzXt9oeS0j7fj5kb74k0/Fl0x+hHV1WBGUhAAEIQODkBBDUJ58CDDgxgSg+X2D2vGpkm8b0UMu0tpCOZHbcIk0e5vgQlevtsxhzqfqKS9XldH2np9GNmdbWmOK2nxQa3TZCmsvTY9KmLQhAAAIQOBoBBPXRUNPRRAlE8Tl2/LSGPbagzsVCf7f18xMN4yi4992cJJGrrCRBK3E7todYXvG2bfAUB/v3Jro2MAsCEIAABCBQRABBXYSJQmdMIIrPQw8b6YNibEEtG3IP6lB4hgSx3wJQZf1uGn3sH1JHYl1XAVYtjcjmKe0uMWSs1IUABCAAgYUSQFAvdOIZ9qcJpC3t9MEYMc4Rrb8Jb2dfpljmoVOgdt9v+QtDQ//d3n9t+Kz0IS5DbfL1k1daoSU+iYEe3qHdPZROKfbHHC9tQQACEIDAggkgqBc8+Qz9HgJeUEvsjSV4E14fnrEv9KLPdGhLsbdZvvJA5dxOIH36K60ju3JPcZMnWgJ6ZTl50cdmUmoj5SAAAQhAAAKjEUBQj4aShmZKQI/jTtu21fBQ+8c964EoEpBjJolThVSs9zRaI4ylrTudQMieuBWeHhaTxl7Laz8mV9qCAAQgAAEIFBNAUBejouCZEoi7fIwZHuG90zvjN7b3209J2yOIt1YobqtXayovrGH/xEn1o/5zT1ZMJzI1TmJqjY92IQABCEAAAlkCCGoWxtIJbAxAenKfWFxaljd1jKT9nr+saegYscJr60tZT318jOX/YvnllsfetSOykcdZDHUC4ZPGrDCPXP/+Rs1jetDHmFfagAAEIAABCNyHAIKaBbF0Aj78QCzG8phuGpGpNj9h+YuOIGxPMZePt05/zPLXu87F0Id45OzyoTBjXhU4BQP6hAAEIACBhRNAUC98ATD8ewjEcImhsc4S6fLArhq+r7e/33ZmrDVGeaRfbfkBbmw7e60QE/3dl/wj1IfyPjO0DAcCEIAABOZGAEE9txnD3hoE1taoPKYp6WmBX265b6iEF4tqQ7HTfduqMd6hbbaFeGytYXmmD4lp9X9hOcVbsxf10BmhPgQgAAEInJQAgvqk+Ol8QgR+12zxezpLHPa5mc/fiKjhHSN2+pgY27bE0w4eEtOlJw4bK5ti18+N0THng74gAAEIQGACBBDUE5gETJgEge8xK14TLOkiquW1jY/X3tlnig8uFZmTALHHCIlpefL3bYlXOgZ/4nHZiPHSupSDAAQgAAEITIoAgnpS04ExJybgQzW8KRJ8H7T87yy/J2Pjc+yzF1uW4ExJIlqxwdsTj2ms7lfWkOLCvZje2fuSeOmcDWLFw13Gmh3agQAEIACBkxJAUJ8UP51PkIDfzi1n3lvtw1+wLDF5teXnWv7iUFBiWnHBlxMcXx+TJKL15MO1q/xue60TBnHok/zuKgoXUVskCEAAAhCAwCwJIKhnOW0YXZGAhJ7CGry3uUt3WyssMS3BeS4peu4lovt6phMTL6jFrE+8+rnwZRwQgAAEIDBzAgjqmU8g5lcjoBjfayxvCnvQziAvtHxZWH4uxa43QyWoUyrZY7p0bOlpiQjqUmKUgwAEIACBSRJAUE9yWjBqYgTWZs91lvXUw78QxKUE9K2W5ZE+l5sP0xB9nHP6bMwdOVJ4jdjp5k0SBCAAAQhAYJYEENSznDaMPjEBCWyJ590ZiuiEViEZH7Dsb0LUycNYj2VXPwjqEy9kuocABCAAgXEIIKjH4UgrEDg3AjHU41dtgE8e+QQiPX5cJyZ6+A0JAhCAAAQgMEsCCOpZThtGQ6AqgVXjPfbeaYnp20buVTuHKFYdQT0yWJqDAAQgAIHjEkBQH5c3vUFgDgT0BMONM/TSXo8Z6pGaTv0ofObhcwCDjRCAAAQgAIEcAQQ16wICEPAEVvbGP8BFYldb2tXYBvBma1c3e95p+RFMAwQgAAEIQGCuBBDUc5057IZAHQIX1qweoZ6SRK/21a6RXm2NPt/yH1u+f40OaBMCEIAABCBwDAII6mNQpg8IzIeAdvZYOXPlnd5WMn9j7SrsQ4n/RZUg0ywEIAABCNQnwEGsPmN6gMCcCNztjK0d2+wFtXb52M0JFLZCAAIQgAAEEgEENWsBAhBIBOKDXGo/cEU7fGinDyXdlHhuD8ZhZUEAAhCAwEIIIKgXMtEMEwIFBNZWRntDp3RpL2rs7pHa94JaT0qsceNjwbApAgEIQAACEBhGAEE9jB+1IXBOBDY2mBTTrHG91vLzKg7Qe8RrxmpXHAJNQwACEIAABLgRiDUAAQjcS+BH7eULHZB32OtvqAhoZW3rJkilZ1q+pWJfNA0BCEAAAhCoRgAPdTW0NAyB2RF4mln8Jmf1z9trfVYreUGtrfm0RR8JAhCAAAQgMDsCCOrZTRkGQ6AagbW17GOo5TGW57hW0qPNf69pHEFdizLtQgACEIBAdQII6uqI6QACsyGAoJ7NVGEoBCAAAQhMiQCCekqzgS0QOC0B7zGWJVvLulmwVsJDXYss7UIAAhCAwFEJIKiPipvOIDB5AvFJiTUfuLIyGummREI+Jr80MBACEIAABNoIIKhZGxCAgCfwI/bmevfBTfb6xkqIENSVwNIsBCAAAQgclwCC+ri86Q0CUycQd/p4sxn8TZWM9vtQ6wEyl5X6oVkIQAACEIBAVQII6qp4aRwCsyMQHz/+chvBDZVGgaCuBJZmIQABCEDguAQQ1MflTW8QmDqBeGOi9oZWfHONtLZG0zZ9PNilBmHahAAEIACBoxBAUB8FM51AYFYE/I2JO7NcNybWSF5Q8+jxGoRpEwIQgAAEjkIAQX0UzHQCgVkRiDcm1trpY2NUfqoh80T7++5ZUcJYCEAAAhCAQEMAQc1SgAAEIoFr7YM3ug9r3TDoBXUt0c7sQgACEIAABKoTQFBXR0wHEJgdAcVR/6blBzWWv8/+PrbCKLQ9n7zhSgjqCoBpEgIQgAAEjkMAQX0czvQCgbkRuMMMfpwzukZIhhfUD7e+fn9ukLAXAhCAAAQgIAIIatYBBCCQI7CyD9NTDPW94pslqsdMCitReMknLX/OmA3TFgQgAAEIQOCYBBDUx6RNXxCYFwHdMLhxJo+9tV3yUH/U+njovNBgLQQgAAEIQOBeAghqVgMEINBGIO5JvbOCY26hJ7HOLh+sPwhAAAIQmD0BBPXsp5ABQKAqgeilHnPHj7VZnh7swj7UVaeRxiEAAQhAoCYBBHVNurQNgfkTiF5q3Tgo8TvGntH+0eNjh5PMnzwjgAAEIACB2RBAUM9mqjAUAicjEB/0sjNLxgj98B5qBPXJppeOIQABCEBgKAEE9VCC1IfAMgj4x5FrxGPs+rGxdlIMNYJ6GeuIUUIAAhA4SwII6rOcVgYFgdEJrKxFv42eOniy5dsG9KT46bVlhZHI480+1ANgUhUCEIAABE5HAEF9Ovb0DIG5EZD4TTcRyvabLN/YcxD+oS6X1oZudiRBAAIQgAAEZkkAQT3LacNoCJyMgPaMfnDTuzzKesJh16QbHd9leWV5zJscu9pBeQhAAAIQgMAoBBDUo2CkEQgshkC8QbFP7PP3Ga1XNsRusb9qgwQBCEAAAhCYLQEE9WynDsMhcBIC8ir7WGp5mBWuIWFckrRV3tssX9kU7iPIS/qhDAQgAAEIQOBoBBDUR0NNRxA4GwIK15Aw9ulme/P9B0Z4Yd9fZ1khH0oft3y/s6HCQCAAAQhAYLEEENSLnXoGDoHeBFZWM+74oca048fTLcfdOiSgtT3eta5HlZEAv+xtBRUhAAEIQAACEyGAoJ7IRGAGBGZGQB7qN1qWuM6lnX2ovaolnNehnD5XqIfKkCAAAQhAAAKzJ4Cgnv0UMgAInJSAPM+bDhZcWll5ptlzugM0ikIAAhCAwLQJIKinPT9YB4E5EJCn2odz5GyWgH6pZcVakyAAAQhAAAJnRQBBfVbTyWAgcDICelDLUy1/yPJnN1YodlpC+nbLl83rkxlIxxCAAAQgAIFaBBDUtcjSLgQgAAEIQAACEIDAIgggqBcxzQwSAhCAAAQgAAEIQKAWAQR1LbK0CwEIQAACEIAABCCwCAII6kVMM4OEAAQgAAEIQAACEKhFAEFdiyztQgACEIAABCAAAQgsggCCehHTzCAhAAEIQAACEIAABGoRQFDXIku7EIAABCAAAQhAAAKLIICgXsQ0M0gIQAACEIAABCAAgVoEENS1yNIuBCAAAQhAAAIQgMAiCCCoFzHNDBICEIAABCAAAQhAoBYBBHUtsrQLAQhAAAIQgAAEILAIAgjqRUwzg4QABCAAAQhAAAIQqEUAQV2LLO1CAAIQgAAEIAABCCyCAIJ6EdPMICEAAQhAAAIQgAAEahFAUNciS7sQgAAEIAABCEAAAosggKBexDQzSAhAAAIQgAAEIACBWgQQ1LXI0i4EIAABCEAAAhCAwCIIIKgXMc0MEgIQgAAEIAABCECgFgEEdS2ytAsBCEAAAhCAAAQgsAgCCOpFTDODhAAEIAABCEAAAhCoRQBBXYss7UIAAhCAAAQgAAEILIIAgnoR08wgIQABCEAAAhCAAARqEUBQ1yJLuxCAAAQgAAEIQAACiyCAoF7ENDNICEAAAhCAAAQgAIFaBBDUtcjSLgQgAAEIQAACEIDAIgggqBcxzQwSAhCAAAQgAAEIQKAWAQR1LbK0CwEIQAACEIAABCCwCAII6kVMM4OEAAQgAAEIQAACEKhFAEFdiyztQgACEIAABCAAAQgsggCCehHTzCAhAAEIQAACEIAABGoRQFDXIku7EIAABCAAAQhAAAKLIICgXsQ0M0gIQAACEIAABCAAgVoEENS1yNIuBCAAAQhAAAIQgMAiCCCoFzHNDBICEIAABCAAAQhAoBYBBHUtsrQLAQhAAAIQgAAEILAIAgjqRUwzg4QABCAAAQhAAAIQqEUAQV2LLO1CAAIQgAAEIAABCCyCwP8HRElcQoY5r4MAAAAASUVORK5CYII=', 'kolonos@gmail.com', 'staff@gmail.com');
INSERT INTO earnit."Signatures" VALUES (2, 'data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAtQAAADJCAYAAAAD+qWcAAAgAElEQVR4Xu2dC9AFSVXfEZD3I4uoy8Pdi6EUCLCAiUIC7sUYgwFhSaCIkAqfPIwQcddKiECCfDwEKShYMECMgb0IBIla7EaIiRq4m1CIlgKLQSAQucs7ILtZFBQQNue3TMOh6bl3eqZn7jz+XdV1XzPdp3/dd+bfZ870fNO1lERABERABERABERABERABFoT+KbWe2pHERABERABERABERABERCBa0lQaxCIgAiIgAiIgAiIgAiIQAcCEtQd4GlXERABERABERABERABEZCg1hgQAREQAREQAREQAREQgQ4EJKg7wNOuIiACIiACIiACIiACIiBBrTEgAiIgAiIgAiIgAiIgAh0ISFB3gKddRUAEREAEREAEREAERECCWmNABERABERABERABERABDoQkKDuAE+7ioAIiIAIiIAIiIAIiIAEtcaACIiACIiACIiACIiACHQgIEHdAZ52FQEREAEREAEREAEREAEJao0BERABERABERABERABEehAQIK6AzztKgIiIAIiIAIiIAIiIAIS1BoDIiACIiACIiACIiACItCBgAR1B3jaVQREQAREQAREQAREQAQkqDUGREAEREAEREAEREAERKADAQnqDvC0qwiIgAiIgAiIgAiIgAhIUGsMiIAIiIAIiIAIiIAIiEAHAhLUHeBp11YE/prtdZbl76z2Xtkr351tObznJ74jvbN6vax6fwN7PbP6LmwTDPl/9mZX5bBfKyO1kwiIgAiIgAiIgAg0JSBB3ZSUtsslgNi9W5URy7xfWb6F5ZvlFtZye0Q1+XLLn7f8QcufqMoKwrtl0dpNBERABERABERABL5CQIJaI6E0gbUV+CDL51UCunT5pctDWF9s+UWWea8kAiIgAiIgAiIgAlkEJKizcGnjPQQQ0i+0jCd6X7rKfryO5Sssv93yqhKyhGvgSeaVHMI5eL15td2d7fW21e+EffjtSnTOhVbIT5coSGWIgAiIgAiIgAgsh4AE9XL6uq+Wrq3gp1nmNU4I3q3lneVLLRN+EQRzSXsQ3SHEhNdzLIcQk1VmRdiHqN5k7qfNRUAEREAEREAEFkpAgnqhHV+g2QjWiyrh6otDkCKcEaUIaT4fOwVxfQ8z5D6W1w0MQlA/vWpDg821iQiIgAiIgAiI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', 'kolonos@gmail.com', 'staff@gmail.com');
INSERT INTO earnit."Signatures" VALUES (3, 'data:image/png;base64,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', 'kolonos@gmail.com', 'staff@gmail.com');
INSERT INTO earnit."Signatures" VALUES (4, 'data:image/png;base64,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', 'oooooooooooooooooooooooo@gmai.com', 'staff@gmail.com');
INSERT INTO earnit."Signatures" VALUES (5, 'data:image/png;base64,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', 'hello@gmail.com', 'staff@gmail.com');


--
-- Data for Name: Staff; Type: TABLE DATA; Schema: earnit; Owner: dab_di23242b_38
--

INSERT INTO earnit."Staff" VALUES ('staff@gmail.com');


--
-- Data for Name: TaxAdvisorForm; Type: TABLE DATA; Schema: earnit; Owner: dab_di23242b_38
--

INSERT INTO earnit."TaxAdvisorForm" VALUES (1, 'j', 'j', 'j', 1, 'j', 'j', 'j', 'j', 'j', 'kolonos@gmail.com', 'staff@gmail.com');
INSERT INTO earnit."TaxAdvisorForm" VALUES (2, '141', '1', '1', 1, '1', '1', '1', '1', '1', 'kolonos@gmail.com', 'staff@gmail.com');
INSERT INTO earnit."TaxAdvisorForm" VALUES (3, '1', '1', '1', 1, '1', '1', '1', '1', '1', 'kolonos@gmail.com', 'staff@gmail.com');
INSERT INTO earnit."TaxAdvisorForm" VALUES (4, '1', '1', '1', 1, '1', '1', '1', '1', '1', 'kolonos@gmail.com', 'staff@gmail.com');
INSERT INTO earnit."TaxAdvisorForm" VALUES (5, '1', '1', '1', 1, '1', '1', '1', '1', '1', 'kolonos@gmail.com', 'staff@gmail.com');
INSERT INTO earnit."TaxAdvisorForm" VALUES (6, '1', '1', '1', 1, '1', '1', '1', '1', '1', 'kolonos@gmail.com', 'staff@gmail.com');
INSERT INTO earnit."TaxAdvisorForm" VALUES (7, '1', '1', '1', 1, '1', '1', '1', '1', '1', 'kolonos@gmail.com', 'staff@gmail.com');
INSERT INTO earnit."TaxAdvisorForm" VALUES (8, '1', '1', '1', 1, '1', '1', '1', '1', '1', 'kolonos@gmail.com', 'staff@gmail.com');
INSERT INTO earnit."TaxAdvisorForm" VALUES (9, '1', '1', '1', 1, '1', '1', '1', '1', '1', 'kolonos@gmail.com', 'staff@gmail.com');
INSERT INTO earnit."TaxAdvisorForm" VALUES (10, '1', '1', '1', 1, '1', '1', '1', '1', '1', 'kolonos@gmail.com', 'staff@gmail.com');
INSERT INTO earnit."TaxAdvisorForm" VALUES (10, '1', '1', '1', 1, '1', '1', '1', '1', '1', 'kolonos@gmail.com', 'staff@gmail.com');
INSERT INTO earnit."TaxAdvisorForm" VALUES (10, '1', '1', '1', 1, '1', '1', '1', '1', '1', 'kolonos@gmail.com', 'staff@gmail.com');
INSERT INTO earnit."TaxAdvisorForm" VALUES (10, '1', '2', '2', 2, '2', '2', '2', '2', '2', 'kolonos@gmail.com', 'staff@gmail.com');
INSERT INTO earnit."TaxAdvisorForm" VALUES (10, '1', '1', '1', 1, '1', '1', '1', '1', '1', 'kolonos@gmail.com', 'staff@gmail.com');
INSERT INTO earnit."TaxAdvisorForm" VALUES (10, '1', '1', '1', 1, '1', '1', '1', '1', '1', 'kolonos@gmail.com', 'staff@gmail.com');
INSERT INTO earnit."TaxAdvisorForm" VALUES (10, '1', '1', '1', 1, '1', '1', '1', '1', '1', 'kolonos@gmail.com', 'staff@gmail.com');
INSERT INTO earnit."TaxAdvisorForm" VALUES (10, '1', '1', '1', 1, '1', '1', '1', '1', '1', 'kolonos@gmail.com', 'staff@gmail.com');
INSERT INTO earnit."TaxAdvisorForm" VALUES (10, '1', '1', '1', 1, '1', '1', '1', '1', '1', 'kolonos@gmail.com', 'staff@gmail.com');
INSERT INTO earnit."TaxAdvisorForm" VALUES (10, '1', '1', '1', 1, '1', '1', '1', '1', '1', 'kolonos@gmail.com', 'staff@gmail.com');
INSERT INTO earnit."TaxAdvisorForm" VALUES (10, '1', '1', '1', 1, '1', '1', '1', '1', '1', 'kolonos@gmail.com', 'staff@gmail.com');
INSERT INTO earnit."TaxAdvisorForm" VALUES (10, '1', '1', '1', 1, '1', '1', '1', '1', '1', 'kolonos@gmail.com', 'staff@gmail.com');
INSERT INTO earnit."TaxAdvisorForm" VALUES (10, '3', '3', '3', 3, '3', '3', '3', '3', '3', 'kolonos@gmail.com', 'staff@gmail.com');
INSERT INTO earnit."TaxAdvisorForm" VALUES (10, '3', '3', '3', 3, '3', '3', '3', '3', '3', 'kolonos@gmail.com', 'staff@gmail.com');
INSERT INTO earnit."TaxAdvisorForm" VALUES (10, '3', '3', '3', 3, '3', '3', '3', '3', '3', 'kolonos@gmail.com', 'staff@gmail.com');
INSERT INTO earnit."TaxAdvisorForm" VALUES (10, '1', '1', '1', 1, '1', '1', '1', '1', '1', 'kolonos@gmail.com', 'staff@gmail.com');
INSERT INTO earnit."TaxAdvisorForm" VALUES (10, '1', '1', '1', 1, '1', '11', '1', '1', '1', 'kolonos@gmail.com', 'staff@gmail.com');
INSERT INTO earnit."TaxAdvisorForm" VALUES (10, 'q', 'q', 'q', 2, 'q', 'q', 'q', '2', '3', 'kolonos@gmail.com', 'staff@gmail.com');
INSERT INTO earnit."TaxAdvisorForm" VALUES (10, '1', '1', '1', 1, '1', '1', '1', '1', '1', 'kolonos@gmail.com', 'staff@gmail.com');
INSERT INTO earnit."TaxAdvisorForm" VALUES (10, '1', '1', '1', 1, '1', '1', '1', '1', '1', 'kolonos@gmail.com', 'staff@gmail.com');
INSERT INTO earnit."TaxAdvisorForm" VALUES (10, '2', '2', '2', 2, '2', '2', '2', '2', '2', 'kolonos@gmail.com', 'staff@gmail.com');
INSERT INTO earnit."TaxAdvisorForm" VALUES (10, '2', '2', '2', 2, '2', '2', '2', '2', '2', 'kolonos@gmail.com', 'staff@gmail.com');
INSERT INTO earnit."TaxAdvisorForm" VALUES (10, '3', '3', '3', 3, '', '3', '3', '3', '3', 'kolonos@gmail.com', 'staff@gmail.com');
INSERT INTO earnit."TaxAdvisorForm" VALUES (NULL, '', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);


--
-- Data for Name: TaxFiling; Type: TABLE DATA; Schema: earnit; Owner: dab_di23242b_38
--

INSERT INTO earnit."TaxFiling" VALUES ('Q2-2024', NULL, NULL, 'arararar@gmail.com', false);
INSERT INTO earnit."TaxFiling" VALUES ('Q4-2025', NULL, NULL, 'kolonos@gmail.com', false);
INSERT INTO earnit."TaxFiling" VALUES ('Q4-2024', NULL, NULL, 'kolonos@gmail.com', false);
INSERT INTO earnit."TaxFiling" VALUES ('Q1-2023', 78098, 16400.5799999999981, 'pppppppppppas@gmail.com', false);
INSERT INTO earnit."TaxFiling" VALUES ('Q3-2024', 275.25, 57.8024999999999949, 'kolonos@gmail.com', false);
INSERT INTO earnit."TaxFiling" VALUES ('Q4-2023', 78897, 16568.369999999999, 'pppppppppppas@gmail.com', false);
INSERT INTO earnit."TaxFiling" VALUES ('Q3-2023', 157874, 33153.5400000000009, 'pppppppppppas@gmail.com', false);
INSERT INTO earnit."TaxFiling" VALUES ('Q2-2024', 45464, 9547.44000000000051, 'skafjlka@gmail.com', false);
INSERT INTO earnit."TaxFiling" VALUES ('Q2-2024', 12193, 2560.52999999999975, 'ugachjsasjdadk@gmail.com', false);
INSERT INTO earnit."TaxFiling" VALUES ('Q2-2023', 157794, 33136.739999999998, 'pppppppppppas@gmail.com', false);
INSERT INTO earnit."TaxFiling" VALUES ('Q1-2025', NULL, NULL, 'pppppppppppas@gmail.com', true);
INSERT INTO earnit."TaxFiling" VALUES ('Q2-2024', 9293853, 1951709.12999999989, 'mmmmmmmmmm@gmail.com', false);
INSERT INTO earnit."TaxFiling" VALUES ('Q4-2024', NULL, NULL, 'pppppppppppas@gmail.com', true);
INSERT INTO earnit."TaxFiling" VALUES ('Q2-2026', 800000, 168000, 'mmmmmmmmmm@gmail.com', false);
INSERT INTO earnit."TaxFiling" VALUES ('Q2-2024', 1000, 210, 's.v.naguine@student.utwente.nl', false);
INSERT INTO earnit."TaxFiling" VALUES ('Q2-2024', 2000, 420, 'somesjgklajl@gmail.com', false);
INSERT INTO earnit."TaxFiling" VALUES ('Q3-2024', NULL, NULL, 'pppppppppppas@gmail.com', true);
INSERT INTO earnit."TaxFiling" VALUES ('Q2-2025', 2333, 489.930000000000007, 'somesjgklajl@gmail.com', false);
INSERT INTO earnit."TaxFiling" VALUES ('Q3-2024', NULL, NULL, 'shyamnaguine77@gmail.com', false);
INSERT INTO earnit."TaxFiling" VALUES ('Q2-2024', 150000, 31500, 'shyamnaguine77@gmail.com', false);
INSERT INTO earnit."TaxFiling" VALUES ('Q2-2024', 61813, 12980.7299999999996, 'pppppppppppas@gmail.com', true);
INSERT INTO earnit."TaxFiling" VALUES ('Q1-2024', NULL, NULL, 'kolonos@gmail.com', false);
INSERT INTO earnit."TaxFiling" VALUES ('Q1-2024', 78897, 16568.369999999999, 'pppppppppppas@gmail.com', false);
INSERT INTO earnit."TaxFiling" VALUES ('Q2-2024', NULL, NULL, 'kolonos@gmail.com', false);
INSERT INTO earnit."TaxFiling" VALUES ('Q3-2023', NULL, NULL, 'kolonos@gmail.com', false);


--
-- Data for Name: User; Type: TABLE DATA; Schema: earnit; Owner: dab_di23242b_38
--

INSERT INTO earnit."User" VALUES ('s.v.naguine@student.utwente.nl', 'mu9J+LHdHo8Ws9rYlAReqcJA/tDKUy4BcdYL982/jnY=', 'T’©ÊxM≠¬''¯0', 'Shyam', 'Naguine');
INSERT INTO earnit."User" VALUES ('beleza@gmail.com', 'Fp8J55yhCfEl91gesKMN/eghlJ0aFvxXMdpO9etSOFc=', '÷OWÂ+A ßH⁄¿Aã', 'beleza', 'karalie');
INSERT INTO earnit."User" VALUES ('adomaskun@gmail.com', 'gcprzi75olT0g/TQf/H3+u/lf64XqcChxY0z0auEjSE=', 'À?“Öæ§î[É-ıá§≤', 'adomas', 'pulsy');
INSERT INTO earnit."User" VALUES ('azazazsa@gmail.com', 'kfW28qOEo4dB33F5F9HQNXD1GhehgBureIJXcDImB1Y=', 'B¬ÏI≠≈ˇbVNTt¨Û', 'John', 'Kenny');
INSERT INTO earnit."User" VALUES ('azazazsakkk@gmail.com', 'jsnzM1S+HutHwchrOlveFEKSL29dgEgny5gDiUz2pM0=', '≤	¨ˇ£iq;Sv˝2π', 'John', 'Kenny');
INSERT INTO earnit."User" VALUES ('azazazsakkkk@gmail.com', 'IKIz+yN4x+UAnAT8ZnuF7g7F6WQTLvYQBHX8kdReO7c=', '≥ﬁC≈Œ„~-π†@˝&', 'John', 'Kenny');
INSERT INTO earnit."User" VALUES ('kolonos@gmail.com', '3C3HZXzXzBlIN4Tw7q6CW/H77hYpfYwSpVnj5V9WdIw=', 'Ì\™xXÔ$é&Ô¶
ç¿l%', NULL, NULL);
INSERT INTO earnit."User" VALUES ('azazazssakkksk@gmail.com', 'rOisXogIs3nRrgiBQ6vxVzIRusYc70ZRWM9k0x/hFAY=', 'v+Ï®§zq–•z≈Må;', 'John', 'Kenny');
INSERT INTO earnit."User" VALUES ('azazaz2ssakkksk@gmail.com', 'VHOyaa3ClR7VorD+9X4j7LJqETG3w2KsQIi88ZP+JRo=', 'hö«ßµ@RÅS<≠`⁄£√', 'John', 'Kenny');
INSERT INTO earnit."User" VALUES ('azaza3z2ssakkksk@gmail.com', 'mb94yEh1qtfyKNjY8TNYHn0QiOgsHkhim5uSdKQa5u0=', '1Á?"j´ZÉoŒ÷ñ‹', 'John', 'Kenny');
INSERT INTO earnit."User" VALUES ('azaza3z2ssaadadkkksk@gmail.com', 'Fg8XBqyYzATV/kqgkauWHP8Zq0PO3EbtVmv003imosc=', 'ôÅ/2y]]rÚèR?Ãt', 'John', 'Kenny');
INSERT INTO earnit."User" VALUES ('staff@gmail.com', 'hEATQPxcQ7Xm9mYR+9eKaN2t2XBIA2P84CSQ+7fY3RE=', '%&®no„’DS€kÙÑ{ì', NULL, NULL);
INSERT INTO earnit."User" VALUES ('eeeeeeeeee@gmail.com', 'dd9Aob6csfBxNDLeXpgp+SaiXw1KwGtrhN7lKWDttJU=', 'ÑÍòŸ†ëÈ®''3„[íq˜n', 'John', 'Kenny');
INSERT INTO earnit."User" VALUES ('shyamnaguine77@gmail.com', 'oH9EXfXgBtuV/OPqwU1Ijx47NQvm0U/1luCx0vlphxs=', '√¢ΩÇ∏-ç¶wRóÌ©', 'Shyam', 'Naguine');
INSERT INTO earnit."User" VALUES ('agjahkgakgaklgj@gmail.com', 'FD2XFCE/hVdA0DQsnjmZs9uXpfldzwM+UsMCuJyo9M8=', 'ı8kI)s„?çæ˙zK_', 'aafaafafaf', 'afafafajnkj');
INSERT INTO earnit."User" VALUES ('myfriendisgay@gmail.com', '8KtWUpzzevXiGMxK5RJl0E4T6+gPMvSoa784QgZ35L4=', '‹M q°"$±2¿˚˙±ú5∑', 'adomas', 'hazelak');
INSERT INTO earnit."User" VALUES ('aefhaefahkazsfk@gmail.com', 'LsKXV8o6L4htivcRngXb0I808sZHztC4rwIl23jj44U=', '&…ì—≤∫ ’e/H√', 'qwawewe', 'sdfdsfs');
INSERT INTO earnit."User" VALUES ('skafjlka@gmail.com', 'hK9E9QP+QdjbvhpQ8R/McuNatgJFWPJZxEptNb/YEYM=', '¶Î•)‡øTp!À≈˜@e~', 'agmsdljgwdklsg', 'gakjngdjka');
INSERT INTO earnit."User" VALUES ('skafjldsvsdfdska@gmail.com', 'cYpWgKgYKuyTClwZgSiTlOqCjgkb9x3SnQQniXVNfhk=', 'yL €ˆ√æJ˘ÚªØ»q', 'scascas', 'sxcaca');
INSERT INTO earnit."User" VALUES ('skafjlkdda@gmail.com', 'aYE0yG0z53wpGHLSloPolW0wi+ZGHYYYvgSobDgloZQ=', 'nÆv>b€å†,ÓOû…úÀ√', 'kjjsksdjgklsdjg', 'sjkglksdkglks');
INSERT INTO earnit."User" VALUES ('skafjlk232323a@gmail.com', 'RkVqPDBgGRtswqZYhtnaQ6IQAVY0l7NM96E8fTVOPR0=', 'µMª¡-˝R3¸+◊D•ˆÛ', 'jakljgjklasjgklasjg', 'ajngkljangjkangkjmsa');
INSERT INTO earnit."User" VALUES ('adomaskhhun@gmail.com', 'sG8GypN50BjATdyB6DWak7iDOrD6BCagENxuaud+C+g=', 'ˆXó÷«˛ÈqÖwäƒs', 'THoma', 'username');
INSERT INTO earnit."User" VALUES ('99999999@gmail.com', 'r3TS/dys2ix68kw7taKECM/HAmnIaGme1CzSgWRgUss=', 'Ÿ∏…5÷]Ë(Eû÷†N»≠', 'ada', 'adada');
INSERT INTO earnit."User" VALUES ('zazalover@gmail.com', '53Q+iri6NeoO9w09xHJ+oYhO2Q0MCpa6QfzE2SBIoCQ=', 'üëp1ËÃˇqπÑp°', 'zazalover', 'zazalover');
INSERT INTO earnit."User" VALUES ('skafjl2332ka@gmail.com', 'azKYA16t/SXzicqoH+yyw8cwQa+oCblHfhyn2goldco=', 'Ù/,	<uƒ}‹47ß', 'pleasework', 'pleasework');
INSERT INTO earnit."User" VALUES ('zzzzzzzzzzz@gmail.com', 'IcAWz9HYvEbceKOP99l7OLXN8yOtpyCtv6G45sPqEB4=', 'ÿWäø9>ûB·≈§˛“^5«', 'iokfafa', 'agijaklgjails');
INSERT INTO earnit."User" VALUES ('98902jkjjfksaf@gmail.com', 'OXFQ8lwTcbxpmRIWkdymNCXhs3MFhcrBphSzZZ2+mDM=', '¨ºÚ⁄M	H/.¨]ÅÃú', 'eeeeee', 'eeeeee');
INSERT INTO earnit."User" VALUES ('rgrgrskekhfaekh@gmail.com', 'axAfg41EO2D7q+Tg8OPV67KJSAEnmm4SOBYFJPw7z6I=', 'AÈæ˘hÏâ	àﬁ◊Ê5ª|', 'asdasdaa', 'asdasdaw');
INSERT INTO earnit."User" VALUES ('wdajdajd@gmail.com', 'Sy0+BF2dxGKekFpPpxd0e1+i+B60OSCxezcPKjHCzds=', 'ÒûÒú¨nã=°ESø', 'dadwdkhawd', 'afhadhaw');
INSERT INTO earnit."User" VALUES ('afkhafkhawfhawfkh@gmail.com', 'hVehUr1kAkVVe74n6Z/R5bIb0EvhlNv9cTy4JIEDh24=', 'ûEiÆ˙Ïƒù¥:F6r', 'afawfwfawf', 'aefaaawfawf');
INSERT INTO earnit."User" VALUES ('mmmmmmmmmmm@gmail.com', 'md9K2RtfD9YAoub8IyqELLZ4koro4rVaYBU5+WoAk0I=', '´ª¸◊ØkrùÀà˘˘.˚', 'mmmmmmmmmm', 'mmmmmmmmmm');
INSERT INTO earnit."User" VALUES ('ffffffffffffffffff@gmail.com', '/AmyLTWyussvPUyopdts/brJae1rI8I1Z6YDknjg5gk=', '&ë
$∞†˜e—ﬁ
ÛÔd', 'ffffffffffffffffff', 'ffffffffffffffffff');
INSERT INTO earnit."User" VALUES ('lalalalalal@gmail.com', 'kdc6YWYLnQm0wsJGzgsR5bl+cKcWidr3DbqW1RYWlQs=', 'mM,ÊNP°ÑµíàÖÒ[', 'THomeea', 'asfaf');
INSERT INTO earnit."User" VALUES ('eeeeeeeeezzzzzzzz@gmail.com', 'erxmPPnJpj0y1pSezEXPEb9z6RiRo6fNaXZRnqoKHbo=', '^L;¡ñ©‘Ã2ô‘GÚy‰Â', 'THoma', 'username');
INSERT INTO earnit."User" VALUES ('vvvvvvvvvvvv@gmail.com', 'Xcd8EARjDKbGgsPnJx6DW6ON/wRxecVsjHL9LQRWcIk=', '˛3”ŸâvÆ~øpI(ì', 'THoma', 'username');
INSERT INTO earnit."User" VALUES ('mmmmmmm@gmail.com', 'jCmoRP1ClUcqcHKH+6S1UF9kW//FTeGn2U8H033HkNc=', 'Èa&è;‡ŸÔIõª', 'THoma', 'username');
INSERT INTO earnit."User" VALUES ('mmmmmmmmmm@gmail.com', 's7h2wgIersUD3RPKTmhCCtyPeiXI1tjNRzr8VOW+/MA=', 'ØùﬁÏ ƒÈ∑É:6ç^◊ü', 'Raaaaaaaaaaah', 'surname');
INSERT INTO earnit."User" VALUES ('arararar@gmail.com', 'jysPD3EaRfuo756OnNzhL28TTwgpr/daC3eanDJCFxw=', 'á9˝NLu§≤U–·pû•¬', 'ajgaklgjl', 'agasmglka');
INSERT INTO earnit."User" VALUES ('wwwwwwww@gmail.com', '4TeBMdKuQ//t9v1FV4en0FIobKFnwgHGhgIk2RXKdJY=', '≥ÖÔ(Ù&^b˛ît}c‚c', 'wwwwwwww', 'wwwwwwww');
INSERT INTO earnit."User" VALUES ('vvvvvvvvvvvvvvvvvv@gmail.com', 'UR+SmucAcU2pxbEcpE8aQZ3XOCTSqPaHyE+rpSgCKwc=', '˘3”¨Â9Ööl¶ù', 'asfasfjkafj', 'asfkasflkasf');
INSERT INTO earnit."User" VALUES ('ahfwafwafwah@gmail.com', 'u50/Q5i3ouuAKxY2TtuNoNv4S3rkNTYFWl4rrP+BT74=', '¸ƒÌT◊RıÊb“&¸Ö', 'fsahjdawkawk', 'zahfafhawhjkaw');
INSERT INTO earnit."User" VALUES ('exampl3r@gmail.com', 'EASR98ZV6nC92rU7WJtQTJbihL64re43mCujOtcmhMk=', '^B⁄â"◊K—⁄+¬k0í!U', 'Thomas', 'ChooChoo');
INSERT INTO earnit."User" VALUES ('a.puslys@student.utwente.nl', 'y57BwcKzTctaOgMs/veJhtVpQah8o6sNIuQ90b2RrOY=', 'S7º´_ﬂOG¬Á$˚ˆú', 'ado', 'mas');
INSERT INTO earnit."User" VALUES ('cfkawhwdjkwdkja@gmail.com', 'UcCgBnG6x7WC4QwXKxeazadaiL260eH33qKlHyTkhaE=', 'ﬁ£‚=gX±≤æÉ˝RM28', 'dawduawdka', 'svsfeshfekjfskj');
INSERT INTO earnit."User" VALUES ('asfaf@gmail.com', 'KTJtM+QaTl3U3oLya8WHY4yREXI7gmqO3DCcUYsHfI8=', '`®{ò.(&ÓÔXÑ≥¨', 'jsalklasflak', 'jsalklasflak');
INSERT INTO earnit."User" VALUES ('gggggggggggggg@gmail.com', 'mEHnlRBRYKzGcEVl0YBk2wYrkcjpuMi2jq682G6/ulM=', 'GuŒôEB.[Äèà`|Y', 'hjsdjsdfk', 'hjsdjsdfk');
INSERT INTO earnit."User" VALUES ('ugachjsasjdadk@gmail.com', 'TM4nKVCP2SCStG9iNdL296Wg0SP2OCYH/rW8zohEpw8=', '√{£äÕ±û?,ywòˇT^', 'DSHUFUSF', 'HCJVXKJV');
INSERT INTO earnit."User" VALUES ('akgklajgklajgskl@gmail.com', 'T+Jt6Tyf4YuX+FWNJVUElnRN8EQZhjtV2X4RToH1jE8=', 'á*Ê‘¨ÛÎxÕ<˚°≠Â)k', 'bjhbhjbnkj', 'adadad');
INSERT INTO earnit."User" VALUES ('pppppppppppppppppppppp@gmail.com', 'Xi8jXpjO8BAj6InkIciZl4GQz+ulNherAL/ziHz6HzA=', '6r3ˇDöÙØã∆“íÀ', 'askalskalf', 'askjfaklfsjla');
INSERT INTO earnit."User" VALUES ('oooooooooooooooooooooooo@gmai.com', 'wfo3ou+5m/X6qnJbZX5tY7Rcemdz7u7vAl/C4fKAMws=', '|ûPºo∆y∞ÖJo/õ$', 'ajsasfjhkasf', 'ajsasfjhkasf');
INSERT INTO earnit."User" VALUES ('somesjgklajl@gmail.com', 'eK8w0ElSEpeMwTLXP6WFE2Q1x30loA4mzikXVzgOcoo=', 'éƒsv¯“¿lh™2˙XèrË', 'asjfkajsfk', 'afhakjfh');
INSERT INTO earnit."User" VALUES ('cccccccccccccccc@gmail.com', 'wewBC+csPzmwCrogf9JL1i5xQBpm3zmslE09hrxMFqo=', 'Nœ‰õ5ë@d<≥ ', 'asfjaklsf', 'asfjaklsf');
INSERT INTO earnit."User" VALUES ('samuultimate@gmail.com', 'X5oyYc5F9/nnRTUzKfdHuzHO5zhRhqXT1BAVEnY2AmY=', 'önGÚÛO¨z#Ø°√', 'Samu', 'suhendi');
INSERT INTO earnit."User" VALUES ('afefesfeskjfaekhf@gmail.com', '9+rgt0GLA5MKpLPKY3NPriMumcDwYcCBSVAsorX29AM=', 'rËÏ^¢µk—’üÑi‰', 'SHyam', 'naguine');
INSERT INTO earnit."User" VALUES ('zzzzzzzzzzzzz@gmail.com', 'mu7TnUVYqHf0u+iMph0k4JqAgaNnnlHXj5QAOPx62eI=', 'ß>ßä¨Ö!w∫05S', 'ajflkajglagj', 'agjalkgjalkgjl');
INSERT INTO earnit."User" VALUES ('iiiiiiiiiiiiiiiiiiii@gmail.com', '47H2cBEakzrY8E2VQbNJPULJn15aZQ49TLGCBd/k33k=', ';lH{¡·Ö°îÆbu∆s‘', 'iwueriwoeru', 'aisjiasjlaslfk');
INSERT INTO earnit."User" VALUES ('faejfjekfaekj@gmail.com', '2bjCpoYUx4dIHevtI2YCW4DXoOBcVIGgIPYoaXnEIGM=', '+ıwı™E+ ÉöZ·y', 'alex', 'galaxy');
INSERT INTO earnit."User" VALUES ('vvvvvvv@gmail.com', 'HYUqDN7+sszQNHojVuV8xwT3Tj79yzA6Y3IF5BSnzBI=', 'ŸoävÑYˇ¬^r“¨/»Y', 'ajfjalkjfl', 'ajfajfk');
INSERT INTO earnit."User" VALUES ('hello@gmail.com', '1UnEq8YMW9CTCGWOVT8X36JX6AOLege9+WNRWz/n5qY=', 'Du¨Î±me¡≠‰ÚpqcÅ''', 'HE', 'HELLO');
INSERT INTO earnit."User" VALUES ('qqqqqqqqqqqqqqq@gmail.com', 'CsrSWhtK4mEnv+NUjJ75BUO5TK0JXyhuECBz8+YNl1o=', 'í€`È–¬ßÇ¯xæÏÎ÷ë', 'jsakljakslfjaf', 'jsakljakslfjaf');
INSERT INTO earnit."User" VALUES ('rrrrrrrrr@gmail.com', 'H90HxpEOisTaEK0xKfno64IK1t4KRl1fkfcPtwIgWnE=', 'w≠KM)ûú’jU"‚—', 'asgijaligjal', 'aksgklagsla');
INSERT INTO earnit."User" VALUES ('yyyyyyyyyyyyyyy@gmail.com', 'hmCyMiSw7rVZcqS+k0JhYZr4F1Eq3eM2u/R1JD/1T3s=', 'mÌ«''d&øi>˘.4', 'jasfaskfjas', 'jasfaskfjas');
INSERT INTO earnit."User" VALUES ('eeeeeeeeeeeeeeeeeeeeeee@gmail.com', 'joJa0SyhBTiJSBc/GVGES+Tboi/8kFugSS+XUTdjFTg=', '%J«6}°ªÕ—˘…«$™ñ¢', 'akjglaskgjlk', 'akjglaskgjlk');
INSERT INTO earnit."User" VALUES ('rrrrrrrrrrrrrrrrrrrrrrrrrrrr@gmail.com', 'cb7a2cJsZWBhKpSB2hiEecm0CP9X5nQ62y0CExWk+0Y=', 'Ærüu=ÃÚ[ø—lO5›¥ï', 'jashjashfjkasf', 'asfjasfjkasfklsa');
INSERT INTO earnit."User" VALUES ('aaaaaaaaaaaaaaaaaaaaa@gmail.com', 'zqHSHF1/WuKAAv1GZQtxPNmvGy1FC5gVyqQYEVpGdwo=', 'Y*∂QôA¯Sƒæåz¥øû', 'aaaaaaaaaaaaaaaaaaaaa', 'aaaaaaaaaaaaaaaaaaaaa');
INSERT INTO earnit."User" VALUES ('wwwwwwwwwwwwwwww@gmail.com', 'ewqwfcVPukaF2i37Z/QYelvYwoUGsgC+2L1+Dhz0bss=', '›krKø\ ˜!éÑuÒõ£3', 'ajsklfjakljfklasf', 'askflafklakfsls');
INSERT INTO earnit."User" VALUES ('qqqq@gmail.com', 'euLTbmg+YcTEo3BiXbYeX8MLpIdCKGYaUhSQ6FwoMx0=', 'õˆ¯ÿ„ÑÎB»∫Î[1', 'hjajkshjkasfk', 'afskjafs');
INSERT INTO earnit."User" VALUES ('pppppppp@gmail.com', 'IC3QI+M/H/st366S5zh81528/V0rBovdlNLe522QROc=', '›≤ìm
 ùhè(6Àk', 'pppppppp', 'pppppppp');
INSERT INTO earnit."User" VALUES ('ooooooo@gmail.com', 'sXtXfUtWH5rLJM2YUDYtGw+gTBMouCbUInuiLWGo22M=', '±Ôùl‡tÏN€Z…]''', 'sjfalksjfkl', 'sjfalksjfkl');
INSERT INTO earnit."User" VALUES ('kkkkkkkkkk@gmail.com', 'PdZXV3EfsptS4QkOqUaloGDpV215ah92+9fSi0l/Dvg=', 'ç£Dh∂A+AóâoLΩ-Û', 'kkkkkkkkkk', 'kkkkkkkkkk');
INSERT INTO earnit."User" VALUES ('pppppppppppa@gmail.com', 'jEK6p6zzCcslDhDuAY4o0ymxO/cTxUK7BzSJrmdDkuY=', '˜ô∏R{èïBÓ‹<ÏM&+', 'asjfhsak', 'asfasfasf');
INSERT INTO earnit."User" VALUES ('pppppppppppas@gmail.com', '8+iMFaCrQiaeutPHAJeTNMUUx3TYDU0WOOByDlkA0Ls=', '~µÏ∂∆4ˇìü :¥Œí', 'asfa', 'asfa');
INSERT INTO earnit."User" VALUES ('asdasdsadasd@gmail.com', 'cwzpWDHnvHZ14sJV1bg2PLPMEsAIob2IdFR46Bu+OFE=', '"∆ÌIåË^œÚ≈”‘pÚ', 'asdasd', 'asdasd');
INSERT INTO earnit."User" VALUES ('ggggggggggg@gmail.com', 'M6RImrTX/JGJZG6a8SNEdgzH+B2Dya0+r+ux1yaNiHU=', '‘ún÷ÏÁ{—0nlIvy“', 'asnaksglk', 'asnaksglk');
INSERT INTO earnit."User" VALUES ('awdawiudwd@gmail.com', 'IKlB2s8QiKAYo8RWMXeJBPM4TWOIosKdpfbNwKZZ6xc=', '6"/)—àµó¢#vÌCü', 'efiuefkhu', 'esufewfoeif');


--
-- Data for Name: VatForm; Type: TABLE DATA; Schema: earnit; Owner: dab_di23242b_38
--

INSERT INTO earnit."VatForm" VALUES (1, '3131', '12', true, 3, 'other', 'StreetName', 40, 'A', '69420', 'ENSCHEDE WHY NOT AGAIN', true, 'kolonos@gmail.com', 'staff@gmail.com');
INSERT INTO earnit."VatForm" VALUES (2, '5000', '5000', true, 20, 'other', 'adadfjalsf', 234, 'b', '234', 'viajsflk', true, 'oooooooooooooooooooooooo@gmai.com', 'staff@gmail.com');
INSERT INTO earnit."VatForm" VALUES (3, '1231', '12', true, 3, 'business', 'StreetNamee', 42, 'X', '1444EE', 'Flaviuscity', true, 'hello@gmail.com', 'staff@gmail.com');


--
-- Data for Name: WriteOff; Type: TABLE DATA; Schema: earnit; Owner: dab_di23242b_38
--

INSERT INTO earnit."WriteOff" VALUES (2, 275.25, 'Q1-2024', '2024-01-22', 'kolonos@gmail.com', 'food');
INSERT INTO earnit."WriteOff" VALUES (3, 275.25, 'Q1-2024', '2024-01-22', 'kolonos@gmail.com', 'Vanilla ice cream toes');
INSERT INTO earnit."WriteOff" VALUES (4, 210, 'Q2-2024', '2024-06-04', 'shyamnaguine77@gmail.com', 'Toes');
INSERT INTO earnit."WriteOff" VALUES (5, 348, 'Q2-2024', '2024-06-27', 'somesjgklajl@gmail.com', 'laptop');
INSERT INTO earnit."WriteOff" VALUES (6, 2100, 'Q2-2024', '2024-06-26', 'shyamnaguine77@gmail.com', 'food');
INSERT INTO earnit."WriteOff" VALUES (7, 21030, 'Q2-2023', '2023-04-01', 'pppppppppppas@gmail.com', 'BMW');
INSERT INTO earnit."WriteOff" VALUES (8, 21030, 'Q2-2023', '2023-06-01', 'pppppppppppas@gmail.com', 'BMW');
INSERT INTO earnit."WriteOff" VALUES (9, 21030, 'Q3-2023', '2023-08-01', 'pppppppppppas@gmail.com', 'BMW');
INSERT INTO earnit."WriteOff" VALUES (10, 21030, 'Q4-2023', '2023-10-01', 'pppppppppppas@gmail.com', 'BMW');
INSERT INTO earnit."WriteOff" VALUES (11, 21030, 'Q1-2024', '2024-01-01', 'pppppppppppas@gmail.com', 'BMW');


--
-- Data for Name: pdf_files; Type: TABLE DATA; Schema: earnit; Owner: dab_di23242b_38
--



--
-- Data for Name: student; Type: TABLE DATA; Schema: earnit; Owner: dab_di23242b_38
--

INSERT INTO earnit.student VALUES ('kolonos@gmail.com', NULL, NULL);
INSERT INTO earnit.student VALUES ('exampl3r@gmail.com', 'Thomas', 'ChooChoo');
INSERT INTO earnit.student VALUES ('asfaf@gmail.com', 'jsalklasflak', 'jsalklasflak');
INSERT INTO earnit.student VALUES ('s.v.naguine@student.utwente.nl', 'Shyam', 'Naguine');
INSERT INTO earnit.student VALUES ('beleza@gmail.com', 'beleza', 'karalie');
INSERT INTO earnit.student VALUES ('adomaskun@gmail.com', 'adomas', 'pulsy');
INSERT INTO earnit.student VALUES ('azazazsa@gmail.com', 'John', 'Kenny');
INSERT INTO earnit.student VALUES ('azazazsakkk@gmail.com', 'John', 'Kenny');
INSERT INTO earnit.student VALUES ('azazazsakkkk@gmail.com', 'John', 'Kenny');
INSERT INTO earnit.student VALUES ('azazazssakkksk@gmail.com', 'John', 'Kenny');
INSERT INTO earnit.student VALUES ('azazaz2ssakkksk@gmail.com', 'John', 'Kenny');
INSERT INTO earnit.student VALUES ('azaza3z2ssakkksk@gmail.com', 'John', 'Kenny');
INSERT INTO earnit.student VALUES ('azaza3z2ssaadadkkksk@gmail.com', 'John', 'Kenny');
INSERT INTO earnit.student VALUES ('eeeeeeeeee@gmail.com', 'John', 'Kenny');
INSERT INTO earnit.student VALUES ('shyamnaguine77@gmail.com', 'Shyam', 'Naguine');
INSERT INTO earnit.student VALUES ('agjahkgakgaklgj@gmail.com', 'aafaafafaf', 'afafafajnkj');
INSERT INTO earnit.student VALUES ('myfriendisgay@gmail.com', 'adomas', 'hazelak');
INSERT INTO earnit.student VALUES ('aefhaefahkazsfk@gmail.com', 'qwawewe', 'sdfdsfs');
INSERT INTO earnit.student VALUES ('skafjlka@gmail.com', 'agmsdljgwdklsg', 'gakjngdjka');
INSERT INTO earnit.student VALUES ('skafjldsvsdfdska@gmail.com', 'scascas', 'sxcaca');
INSERT INTO earnit.student VALUES ('skafjlkdda@gmail.com', 'kjjsksdjgklsdjg', 'sjkglksdkglks');
INSERT INTO earnit.student VALUES ('skafjlk232323a@gmail.com', 'jakljgjklasjgklasjg', 'ajngkljangjkangkjmsa');
INSERT INTO earnit.student VALUES ('adomaskhhun@gmail.com', 'THoma', 'username');
INSERT INTO earnit.student VALUES ('99999999@gmail.com', 'ada', 'adada');
INSERT INTO earnit.student VALUES ('zazalover@gmail.com', 'zazalover', 'zazalover');
INSERT INTO earnit.student VALUES ('skafjl2332ka@gmail.com', 'pleasework', 'pleasework');
INSERT INTO earnit.student VALUES ('zzzzzzzzzzz@gmail.com', 'iokfafa', 'agijaklgjails');
INSERT INTO earnit.student VALUES ('98902jkjjfksaf@gmail.com', 'eeeeee', 'eeeeee');
INSERT INTO earnit.student VALUES ('rgrgrskekhfaekh@gmail.com', 'asdasdaa', 'asdasdaw');
INSERT INTO earnit.student VALUES ('wdajdajd@gmail.com', 'dadwdkhawd', 'afhadhaw');
INSERT INTO earnit.student VALUES ('afkhafkhawfhawfkh@gmail.com', 'afawfwfawf', 'aefaaawfawf');
INSERT INTO earnit.student VALUES ('mmmmmmmmmmm@gmail.com', 'mmmmmmmmmm', 'mmmmmmmmmm');
INSERT INTO earnit.student VALUES ('ffffffffffffffffff@gmail.com', 'ffffffffffffffffff', 'ffffffffffffffffff');
INSERT INTO earnit.student VALUES ('lalalalalal@gmail.com', 'THomeea', 'asfaf');
INSERT INTO earnit.student VALUES ('eeeeeeeeezzzzzzzz@gmail.com', 'THoma', 'username');
INSERT INTO earnit.student VALUES ('vvvvvvvvvvvv@gmail.com', 'THoma', 'username');
INSERT INTO earnit.student VALUES ('mmmmmmm@gmail.com', 'THoma', 'username');
INSERT INTO earnit.student VALUES ('mmmmmmmmmm@gmail.com', 'Raaaaaaaaaaah', 'surname');
INSERT INTO earnit.student VALUES ('arararar@gmail.com', 'ajgaklgjl', 'agasmglka');
INSERT INTO earnit.student VALUES ('wwwwwwww@gmail.com', 'wwwwwwww', 'wwwwwwww');
INSERT INTO earnit.student VALUES ('a.puslys@student.utwente.nl', 'ado', 'mas');
INSERT INTO earnit.student VALUES ('akgklajgklajgskl@gmail.com', 'bjhbhjbnkj', 'adadad');
INSERT INTO earnit.student VALUES ('zzzzzzzzzzzzz@gmail.com', 'ajflkajglagj', 'agjalkgjalkgjl');
INSERT INTO earnit.student VALUES ('vvvvvvv@gmail.com', 'ajfjalkjfl', 'ajfajfk');
INSERT INTO earnit.student VALUES ('rrrrrrrrr@gmail.com', 'asgijaligjal', 'aksgklagsla');
INSERT INTO earnit.student VALUES ('eeeeeeeeeeeeeeeeeeeeeee@gmail.com', 'akjglaskgjlk', 'akjglaskgjlk');
INSERT INTO earnit.student VALUES ('wwwwwwwwwwwwwwww@gmail.com', 'ajsklfjakljfklasf', 'askflafklakfsls');
INSERT INTO earnit.student VALUES ('pppppppp@gmail.com', 'pppppppp', 'pppppppp');
INSERT INTO earnit.student VALUES ('kkkkkkkkkk@gmail.com', 'kkkkkkkkkk', 'kkkkkkkkkk');
INSERT INTO earnit.student VALUES ('vvvvvvvvvvvvvvvvvv@gmail.com', 'asfasfjkafj', 'asfkasflkasf');
INSERT INTO earnit.student VALUES ('gggggggggggggg@gmail.com', 'hjsdjsdfk', 'hjsdjsdfk');
INSERT INTO earnit.student VALUES ('pppppppppppppppppppppp@gmail.com', 'askalskalf', 'askjfaklfsjla');
INSERT INTO earnit.student VALUES ('cccccccccccccccc@gmail.com', 'asfjaklsf', 'asfjaklsf');
INSERT INTO earnit.student VALUES ('iiiiiiiiiiiiiiiiiiii@gmail.com', 'iwueriwoeru', 'aisjiasjlaslfk');
INSERT INTO earnit.student VALUES ('qqqqqqqqqqqqqqq@gmail.com', 'jsakljakslfjaf', 'jsakljakslfjaf');
INSERT INTO earnit.student VALUES ('yyyyyyyyyyyyyyy@gmail.com', 'jasfaskfjas', 'jasfaskfjas');
INSERT INTO earnit.student VALUES ('rrrrrrrrrrrrrrrrrrrrrrrrrrrr@gmail.com', 'jashjashfjkasf', 'asfjasfjkasfklsa');
INSERT INTO earnit.student VALUES ('aaaaaaaaaaaaaaaaaaaaa@gmail.com', 'aaaaaaaaaaaaaaaaaaaaa', 'aaaaaaaaaaaaaaaaaaaaa');
INSERT INTO earnit.student VALUES ('qqqq@gmail.com', 'hjajkshjkasfk', 'afskjafs');
INSERT INTO earnit.student VALUES ('ooooooo@gmail.com', 'sjfalksjfkl', 'sjfalksjfkl');
INSERT INTO earnit.student VALUES ('pppppppppppa@gmail.com', 'asjfhsak', 'asfasfasf');
INSERT INTO earnit.student VALUES ('pppppppppppas@gmail.com', 'asfa', 'asfa');
INSERT INTO earnit.student VALUES ('asdasdsadasd@gmail.com', 'asdasd', 'asdasd');
INSERT INTO earnit.student VALUES ('ggggggggggg@gmail.com', 'asnaksglk', 'asnaksglk');
INSERT INTO earnit.student VALUES ('awdawiudwd@gmail.com', 'efiuefkhu', 'esufewfoeif');
INSERT INTO earnit.student VALUES ('ahfwafwafwah@gmail.com', 'fsahjdawkawk', 'zahfafhawhjkaw');
INSERT INTO earnit.student VALUES ('cfkawhwdjkwdkja@gmail.com', 'dawduawdka', 'svsfeshfekjfskj');
INSERT INTO earnit.student VALUES ('ugachjsasjdadk@gmail.com', 'DSHUFUSF', 'HCJVXKJV');
INSERT INTO earnit.student VALUES ('oooooooooooooooooooooooo@gmai.com', 'ajsasfjhkasf', 'ajsasfjhkasf');
INSERT INTO earnit.student VALUES ('somesjgklajl@gmail.com', 'asjfkajsfk', 'afhakjfh');
INSERT INTO earnit.student VALUES ('samuultimate@gmail.com', 'Samu', 'suhendi');
INSERT INTO earnit.student VALUES ('afefesfeskjfaekhf@gmail.com', 'SHyam', 'naguine');
INSERT INTO earnit.student VALUES ('faejfjekfaekj@gmail.com', 'alex', 'galaxy');
INSERT INTO earnit.student VALUES ('hello@gmail.com', 'HE', 'HELLO');


--
-- Name: HistoryOfCompany_formId_seq; Type: SEQUENCE SET; Schema: earnit; Owner: dab_di23242b_38
--

SELECT pg_catalog.setval('earnit."HistoryOfCompany_formId_seq"', 1, false);


--
-- Name: RegisteredStudent_bsn_seq; Type: SEQUENCE SET; Schema: earnit; Owner: dab_di23242b_38
--

SELECT pg_catalog.setval('earnit."RegisteredStudent_bsn_seq"', 11, true);


--
-- Name: RegisteredStudent_btw_seq; Type: SEQUENCE SET; Schema: earnit; Owner: dab_di23242b_38
--

SELECT pg_catalog.setval('earnit."RegisteredStudent_btw_seq"', 11, true);


--
-- Name: User_email_seq; Type: SEQUENCE SET; Schema: earnit; Owner: dab_di23242b_38
--

SELECT pg_catalog.setval('earnit."User_email_seq"', 1, false);


--
-- Name: User_password_seq; Type: SEQUENCE SET; Schema: earnit; Owner: dab_di23242b_38
--

SELECT pg_catalog.setval('earnit."User_password_seq"', 1, false);


--
-- Name: WriteOff_email_seq; Type: SEQUENCE SET; Schema: earnit; Owner: dab_di23242b_38
--

SELECT pg_catalog.setval('earnit."WriteOff_email_seq"', 7, true);


--
-- Name: comment_id_seq; Type: SEQUENCE SET; Schema: earnit; Owner: dab_di23242b_38
--

SELECT pg_catalog.setval('earnit.comment_id_seq', 8, true);


--
-- Name: pdf_files_id_seq; Type: SEQUENCE SET; Schema: earnit; Owner: dab_di23242b_38
--

SELECT pg_catalog.setval('earnit.pdf_files_id_seq', 1, false);


--
-- Name: Comment Comment_pkey; Type: CONSTRAINT; Schema: earnit; Owner: dab_di23242b_38
--

ALTER TABLE ONLY earnit."Comment"
    ADD CONSTRAINT "Comment_pkey" PRIMARY KEY ("commentId");


--
-- Name: Earnings Earnings_pkey; Type: CONSTRAINT; Schema: earnit; Owner: dab_di23242b_38
--

ALTER TABLE ONLY earnit."Earnings"
    ADD CONSTRAINT "Earnings_pkey" PRIMARY KEY ("earningId", email);


--
-- Name: NatureOfCompanyForm NatureOfCompanyForm_pkey; Type: CONSTRAINT; Schema: earnit; Owner: dab_di23242b_38
--

ALTER TABLE ONLY earnit."NatureOfCompanyForm"
    ADD CONSTRAINT "NatureOfCompanyForm_pkey" PRIMARY KEY ("formId");


--
-- Name: RegisteredStudent RegisteredStudent_pkey; Type: CONSTRAINT; Schema: earnit; Owner: dab_di23242b_38
--

ALTER TABLE ONLY earnit."RegisteredStudent"
    ADD CONSTRAINT "RegisteredStudent_pkey" PRIMARY KEY (email);


--
-- Name: Reminder Reminder_pkey; Type: CONSTRAINT; Schema: earnit; Owner: dab_di23242b_38
--

ALTER TABLE ONLY earnit."Reminder"
    ADD CONSTRAINT "Reminder_pkey" PRIMARY KEY ("reminderId");


--
-- Name: Signatures Signatures_pkey; Type: CONSTRAINT; Schema: earnit; Owner: dab_di23242b_38
--

ALTER TABLE ONLY earnit."Signatures"
    ADD CONSTRAINT "Signatures_pkey" PRIMARY KEY ("formId");


--
-- Name: Staff Staff_pkey; Type: CONSTRAINT; Schema: earnit; Owner: dab_di23242b_38
--

ALTER TABLE ONLY earnit."Staff"
    ADD CONSTRAINT "Staff_pkey" PRIMARY KEY (email);


--
-- Name: student Student_pkey; Type: CONSTRAINT; Schema: earnit; Owner: dab_di23242b_38
--

ALTER TABLE ONLY earnit.student
    ADD CONSTRAINT "Student_pkey" PRIMARY KEY (email);


--
-- Name: User User_pkey; Type: CONSTRAINT; Schema: earnit; Owner: dab_di23242b_38
--

ALTER TABLE ONLY earnit."User"
    ADD CONSTRAINT "User_pkey" PRIMARY KEY (email);


--
-- Name: VatForm VatForm_pkey; Type: CONSTRAINT; Schema: earnit; Owner: dab_di23242b_38
--

ALTER TABLE ONLY earnit."VatForm"
    ADD CONSTRAINT "VatForm_pkey" PRIMARY KEY ("formId");


--
-- Name: WriteOff WriteOff_pkey; Type: CONSTRAINT; Schema: earnit; Owner: dab_di23242b_38
--

ALTER TABLE ONLY earnit."WriteOff"
    ADD CONSTRAINT "WriteOff_pkey" PRIMARY KEY ("writeOffId");


--
-- Name: User email; Type: CONSTRAINT; Schema: earnit; Owner: dab_di23242b_38
--

ALTER TABLE ONLY earnit."User"
    ADD CONSTRAINT email UNIQUE (email);


--
-- Name: EmploymentForm formId; Type: CONSTRAINT; Schema: earnit; Owner: dab_di23242b_38
--

ALTER TABLE ONLY earnit."EmploymentForm"
    ADD CONSTRAINT "formId" PRIMARY KEY ("formId");


--
-- Name: EntrepreneurForm id; Type: CONSTRAINT; Schema: earnit; Owner: dab_di23242b_38
--

ALTER TABLE ONLY earnit."EntrepreneurForm"
    ADD CONSTRAINT id PRIMARY KEY (id);


--
-- Name: pdf_files pdf_files_email_key; Type: CONSTRAINT; Schema: earnit; Owner: dab_di23242b_38
--

ALTER TABLE ONLY earnit.pdf_files
    ADD CONSTRAINT pdf_files_email_key UNIQUE (email);


--
-- Name: pdf_files pdf_files_pkey; Type: CONSTRAINT; Schema: earnit; Owner: dab_di23242b_38
--

ALTER TABLE ONLY earnit.pdf_files
    ADD CONSTRAINT pdf_files_pkey PRIMARY KEY (id);


--
-- Name: TaxFiling pkey; Type: CONSTRAINT; Schema: earnit; Owner: dab_di23242b_38
--

ALTER TABLE ONLY earnit."TaxFiling"
    ADD CONSTRAINT pkey PRIMARY KEY (taxid, email);


--
-- Name: EmploymentForm studentEmail; Type: CONSTRAINT; Schema: earnit; Owner: dab_di23242b_38
--

ALTER TABLE ONLY earnit."EmploymentForm"
    ADD CONSTRAINT "studentEmail" UNIQUE ("studentEmail");


--
-- Name: EntrepreneurForm studentemail; Type: CONSTRAINT; Schema: earnit; Owner: dab_di23242b_38
--

ALTER TABLE ONLY earnit."EntrepreneurForm"
    ADD CONSTRAINT studentemail UNIQUE (studentemail);


--
-- Name: Earnings delete; Type: TRIGGER; Schema: earnit; Owner: dab_di23242b_38
--

CREATE TRIGGER delete AFTER DELETE ON earnit."Earnings" FOR EACH ROW EXECUTE PROCEDURE earnit.update_tax_filing_on_delete();


--
-- Name: User delete; Type: TRIGGER; Schema: earnit; Owner: dab_di23242b_38
--

CREATE TRIGGER delete BEFORE DELETE ON earnit."User" FOR EACH ROW EXECUTE PROCEDURE earnit.delete_user_related_data();


--
-- Name: Earnings insert; Type: TRIGGER; Schema: earnit; Owner: dab_di23242b_38
--

CREATE TRIGGER insert AFTER INSERT ON earnit."Earnings" FOR EACH ROW EXECUTE PROCEDURE earnit.update_tax_filing();


--
-- Name: User put_email; Type: TRIGGER; Schema: earnit; Owner: dab_di23242b_38
--

CREATE TRIGGER put_email AFTER INSERT ON earnit."User" FOR EACH ROW EXECUTE PROCEDURE earnit.insert_student_function();


--
-- Name: student registered; Type: TRIGGER; Schema: earnit; Owner: dab_di23242b_38
--

CREATE TRIGGER registered AFTER INSERT ON earnit.student FOR EACH ROW EXECUTE PROCEDURE earnit.add_email_to_registered_student();


--
-- Name: Earnings Earnings_email_fkey; Type: FK CONSTRAINT; Schema: earnit; Owner: dab_di23242b_38
--

ALTER TABLE ONLY earnit."Earnings"
    ADD CONSTRAINT "Earnings_email_fkey" FOREIGN KEY (email) REFERENCES earnit.student(email) MATCH FULL;


--
-- Name: Staff email; Type: FK CONSTRAINT; Schema: earnit; Owner: dab_di23242b_38
--

ALTER TABLE ONLY earnit."Staff"
    ADD CONSTRAINT email FOREIGN KEY (email) REFERENCES earnit."User"(email) MATCH FULL ON UPDATE SET DEFAULT ON DELETE SET DEFAULT;


--
-- Name: Reminder email; Type: FK CONSTRAINT; Schema: earnit; Owner: dab_di23242b_38
--

ALTER TABLE ONLY earnit."Reminder"
    ADD CONSTRAINT email FOREIGN KEY (email) REFERENCES earnit."RegisteredStudent"(email) ON UPDATE SET DEFAULT ON DELETE SET DEFAULT;


--
-- Name: Comment email; Type: FK CONSTRAINT; Schema: earnit; Owner: dab_di23242b_38
--

ALTER TABLE ONLY earnit."Comment"
    ADD CONSTRAINT email FOREIGN KEY ("staffEmail") REFERENCES earnit."Staff"(email) ON UPDATE SET DEFAULT ON DELETE SET DEFAULT;


--
-- Name: RegisteredStudent email; Type: FK CONSTRAINT; Schema: earnit; Owner: dab_di23242b_38
--

ALTER TABLE ONLY earnit."RegisteredStudent"
    ADD CONSTRAINT email FOREIGN KEY (email) REFERENCES earnit.student(email) MATCH FULL ON UPDATE SET DEFAULT ON DELETE RESTRICT;


--
-- Name: student email; Type: FK CONSTRAINT; Schema: earnit; Owner: dab_di23242b_38
--

ALTER TABLE ONLY earnit.student
    ADD CONSTRAINT email FOREIGN KEY (email) REFERENCES earnit."User"(email) MATCH FULL ON UPDATE SET DEFAULT ON DELETE CASCADE;


--
-- Name: WriteOff fk; Type: FK CONSTRAINT; Schema: earnit; Owner: dab_di23242b_38
--

ALTER TABLE ONLY earnit."WriteOff"
    ADD CONSTRAINT fk FOREIGN KEY (taxid, email) REFERENCES earnit."TaxFiling"(taxid, email) ON UPDATE SET DEFAULT ON DELETE SET DEFAULT;


--
-- Name: TaxAdvisorForm staffEmail; Type: FK CONSTRAINT; Schema: earnit; Owner: dab_di23242b_38
--

ALTER TABLE ONLY earnit."TaxAdvisorForm"
    ADD CONSTRAINT "staffEmail" FOREIGN KEY ("staffEmail") REFERENCES earnit."Staff"(email) ON UPDATE SET DEFAULT ON DELETE SET DEFAULT;


--
-- Name: PartnerDetailsForm staffEmail; Type: FK CONSTRAINT; Schema: earnit; Owner: dab_di23242b_38
--

ALTER TABLE ONLY earnit."PartnerDetailsForm"
    ADD CONSTRAINT "staffEmail" FOREIGN KEY ("staffEmail") REFERENCES earnit."Staff"(email) ON UPDATE SET DEFAULT ON DELETE SET DEFAULT;


--
-- Name: HistoryOfCompanyForm staffEmail; Type: FK CONSTRAINT; Schema: earnit; Owner: dab_di23242b_38
--

ALTER TABLE ONLY earnit."HistoryOfCompanyForm"
    ADD CONSTRAINT "staffEmail" FOREIGN KEY ("staffEmail") REFERENCES earnit."Staff"(email) ON UPDATE SET DEFAULT ON DELETE SET DEFAULT;


--
-- Name: EmploymentForm staffEmail; Type: FK CONSTRAINT; Schema: earnit; Owner: dab_di23242b_38
--

ALTER TABLE ONLY earnit."EmploymentForm"
    ADD CONSTRAINT "staffEmail" FOREIGN KEY ("staffEmail") REFERENCES earnit."Staff"(email) ON UPDATE SET DEFAULT ON DELETE SET DEFAULT;


--
-- Name: NatureOfCompanyForm staffEmail; Type: FK CONSTRAINT; Schema: earnit; Owner: dab_di23242b_38
--

ALTER TABLE ONLY earnit."NatureOfCompanyForm"
    ADD CONSTRAINT "staffEmail" FOREIGN KEY ("staffEmail") REFERENCES earnit."Staff"(email) ON UPDATE SET DEFAULT ON DELETE SET DEFAULT;


--
-- Name: EntrepreneurForm staffemail; Type: FK CONSTRAINT; Schema: earnit; Owner: dab_di23242b_38
--

ALTER TABLE ONLY earnit."EntrepreneurForm"
    ADD CONSTRAINT staffemail FOREIGN KEY (staffemail) REFERENCES earnit."Staff"(email) ON UPDATE SET DEFAULT ON DELETE SET DEFAULT;


--
-- Name: TaxAdvisorForm studentEmail; Type: FK CONSTRAINT; Schema: earnit; Owner: dab_di23242b_38
--

ALTER TABLE ONLY earnit."TaxAdvisorForm"
    ADD CONSTRAINT "studentEmail" FOREIGN KEY ("studentEmail") REFERENCES earnit.student(email) ON UPDATE SET DEFAULT ON DELETE SET DEFAULT;


--
-- Name: PartnerDetailsForm studentEmail; Type: FK CONSTRAINT; Schema: earnit; Owner: dab_di23242b_38
--

ALTER TABLE ONLY earnit."PartnerDetailsForm"
    ADD CONSTRAINT "studentEmail" FOREIGN KEY ("studentEmail") REFERENCES earnit.student(email) ON UPDATE SET DEFAULT ON DELETE SET DEFAULT;


--
-- Name: HistoryOfCompanyForm studentEmail; Type: FK CONSTRAINT; Schema: earnit; Owner: dab_di23242b_38
--

ALTER TABLE ONLY earnit."HistoryOfCompanyForm"
    ADD CONSTRAINT "studentEmail" FOREIGN KEY ("studentEmail") REFERENCES earnit.student(email) ON UPDATE SET DEFAULT ON DELETE SET DEFAULT;


--
-- Name: EmploymentForm studentEmail; Type: FK CONSTRAINT; Schema: earnit; Owner: dab_di23242b_38
--

ALTER TABLE ONLY earnit."EmploymentForm"
    ADD CONSTRAINT "studentEmail" FOREIGN KEY ("studentEmail") REFERENCES earnit."RegisteredStudent"(email) ON UPDATE SET DEFAULT ON DELETE SET DEFAULT;


--
-- Name: NatureOfCompanyForm studentEmail; Type: FK CONSTRAINT; Schema: earnit; Owner: dab_di23242b_38
--

ALTER TABLE ONLY earnit."NatureOfCompanyForm"
    ADD CONSTRAINT "studentEmail" FOREIGN KEY ("studentEmail") REFERENCES earnit."RegisteredStudent"(email) ON UPDATE SET DEFAULT ON DELETE SET DEFAULT;


--
-- Name: EntrepreneurForm studentemail; Type: FK CONSTRAINT; Schema: earnit; Owner: dab_di23242b_38
--

ALTER TABLE ONLY earnit."EntrepreneurForm"
    ADD CONSTRAINT studentemail FOREIGN KEY (studentemail) REFERENCES earnit."RegisteredStudent"(email) ON UPDATE SET DEFAULT ON DELETE SET DEFAULT;


--
-- PostgreSQL database dump complete
--

