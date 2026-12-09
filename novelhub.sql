--
-- PostgreSQL database dump
--

\restrict wpxVm9mRDvBHn0Irds2cJ0gbFwXAyV2GUCy9odpuLzyFZagLsEyfA9Zzgh1P0Du

-- Dumped from database version 17.10
-- Dumped by pg_dump version 17.10

-- Started on 2026-12-10 01:23:55

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET transaction_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- TOC entry 217 (class 1259 OID 24603)
-- Name: book; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.book (
    book_id integer NOT NULL,
    author character varying(255),
    book_name character varying(255),
    price real NOT NULL,
    stock_count integer,
    category character varying(255),
    img_url character varying(255)
);


ALTER TABLE public.book OWNER TO postgres;

--
-- TOC entry 218 (class 1259 OID 24610)
-- Name: book_store_user; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.book_store_user (
    username character varying(255) NOT NULL,
    email character varying(255) NOT NULL,
    gender character varying(255) NOT NULL,
    mobile_no bigint NOT NULL,
    pwd character varying(255) NOT NULL
);


ALTER TABLE public.book_store_user OWNER TO postgres;

--
-- TOC entry 219 (class 1259 OID 24617)
-- Name: log_in; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.log_in (
    username character varying(255) NOT NULL,
    email character varying(255),
    pass_word character varying(255)
);


ALTER TABLE public.log_in OWNER TO postgres;

--
-- TOC entry 4900 (class 0 OID 24603)
-- Dependencies: 217
-- Data for Name: book; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.book (book_id, author, book_name, price, stock_count, category, img_url) FROM stdin;
1007	James Clear	Atomic Habits	200	89	Non Fictional	https://encrypted-tbn0.gstatic.com/shopping?q=tbn:ANd9GcS5z6kJbsM7IWZHiXNNUj3NAUSiak1XSpi_kB6fNsGLL4wJdLu7vpHbW7AsmUp0CtH5BL8Ui585rurtuhT3ZjdVKxdO79SILO2JT-jhywdMlfIT4Qz5uosi7Ufp02z97LnKSBs7M5U&usqp=CAc
1004	J K Rowling	Harry Potter	697	48	Fictional	https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQlatr5wxRju7BDKEfiDx8nOrpQcVKGSB3FJRVe0RQ1-w&s=10
1001	Andy Weir	Project Heil Marry	697	48	fiction	https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcS0yIvVp0aXOgcv9qkED3CsWaXBV9qyc55caI4eqJpKKA&s
1005	Peter Newell	Big Hole	500	75	fiction	https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcT2k1oHwpjEOexrS--K03Pb8nqDBOXGgI6ATaa0bR8TFw&s
1006	Sean carrol	The Big Picture	697	89	non-fiction	https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRQR_2NrZ829Y2tkDkr2TTrjC6YTxXkDqlMsfe1iSkbkQ&s=10
\.


--
-- TOC entry 4901 (class 0 OID 24610)
-- Dependencies: 218
-- Data for Name: book_store_user; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.book_store_user (username, email, gender, mobile_no, pwd) FROM stdin;
priya	priya@gmail.com	Female	909789938489	Priya@27
maadhan	madhan@gmail.com	Male	9097899	madhan@27
\.


--
-- TOC entry 4902 (class 0 OID 24617)
-- Dependencies: 219
-- Data for Name: log_in; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.log_in (username, email, pass_word) FROM stdin;
Priya	priya@gmail.com	Priya@27
Madhan	madhank@gmail.com	Madhan@19
\.


--
-- TOC entry 4750 (class 2606 OID 24609)
-- Name: book book_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.book
    ADD CONSTRAINT book_pkey PRIMARY KEY (book_id);


--
-- TOC entry 4752 (class 2606 OID 24616)
-- Name: book_store_user book_store_user_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.book_store_user
    ADD CONSTRAINT book_store_user_pkey PRIMARY KEY (username);


--
-- TOC entry 4754 (class 2606 OID 24623)
-- Name: log_in log_in_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.log_in
    ADD CONSTRAINT log_in_pkey PRIMARY KEY (username);


-- Completed on 2026-12-10 01:23:56

--
-- PostgreSQL database dump complete
--

\unrestrict wpxVm9mRDvBHn0Irds2cJ0gbFwXAyV2GUCy9odpuLzyFZagLsEyfA9Zzgh1P0Du

