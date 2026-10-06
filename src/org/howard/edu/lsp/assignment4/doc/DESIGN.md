# Working with Object-Oriented Principles

Avion Hicks — Large Scale Programming, Fall 2026 — Assignment 4

Object-oriented decomposition of the Event Registration business.

## 1–3. Classes, Attributes, and Behaviors — 75 points

| Class | Description / Responsibility | Attributes | Behaviors (Methods / Operations) |
|---|---|---|---|
| Event (abstract) | Represents any event the company offers. Holds the common event data, controls whether registration is open, and tracks its registrations and waiting list. | eventNumber, name, description, date, startTime, endTime, registrationFee, maxAttendees, registrationOpen, venue, registrations, waitingList | openRegistration(), closeRegistration(), isFree(), isFull(), getAvailableSpaces(), hasSpaceAvailable(), isRegistered(attendee), getRegisteredAttendees(), addRegistration(registration), assignVenue(venue) |
| ProfessionalConference | An event with a keynote speaker and several conference sessions. | keynoteSpeaker, sessions | addSession(session), removeSession(session), getSessions(), changeKeynoteSpeaker(speaker) |
| ConferenceSession | One session held within a professional conference. | sessionTitle, speaker, startTime, endTime, room | reschedule(startTime, endTime), overlapsWith(otherSession), getDuration() |
| TrainingWorkshop | An event led by an instructor that may have a list of required materials. | instructor, requiredMaterials | addRequiredMaterial(material), removeRequiredMaterial(material), getRequiredMaterials(), hasRequiredMaterials(), assignInstructor(instructor) |
| SocialEvent | An event built around a type of entertainment. | entertainmentType | changeEntertainmentType(type), describeEntertainment() |
| Venue | A location where events are held. Keeps the venue's contact and capacity information and the events it hosts. | name, address, maxCapacity, contactPhone, hostedEvents | scheduleEvent(event), removeEvent(event), getHostedEvents(), canAccommodate(numberOfAttendees), isAvailable(date, startTime, endTime) |
| Attendee | A person who may attend events. Holds contact information and the person's registrations. | attendeeId, name, emailAddress, phoneNumber, registrations | registerFor(event), cancelRegistration(event), getRegisteredEvents(), isRegisteredFor(event), calculateFee(event), updateContactInfo(email, phone) |
| IndividualAttendee | An attendee participating on their own behalf; pays the standard registration fee. | (inherits Attendee attributes) | calculateFee(event) – returns the full registration fee |
| CorporateAttendee | An attendee participating on behalf of a company, who may qualify for a discounted fee. | employerName, jobTitle, discountEligible, discountRate | qualifiesForDiscount(), calculateFee(event) – applies the discount when eligible, changeEmployer(employerName, jobTitle) |
| Registration | Links one attendee to one event and records the details of that registration. Resolves the many-to-many relationship between Attendee and Event. | registrationDate, amountCharged, status (active / canceled), attendee, event | cancel(), isActive(), getAmountCharged(), getAttendee(), getEvent() |
| WaitingList | Holds, in order, the attendees waiting for space in a full event. | event, waitingAttendees (ordered) | addAttendee(attendee), removeAttendee(attendee), getNextAttendee(), contains(attendee), isEmpty(), getPosition(attendee) |
| RegistrationSystem | Coordinates the overall process and enforces the business rules: registration must be open, space must be available, and no duplicate registrations. Maintains all events, venues, and attendees. | events, venues, attendees | addEvent(event), addVenue(venue), addAttendee(attendee), registerAttendee(attendee, event), cancelRegistration(attendee, event), addToWaitingList(attendee, event), promoteFromWaitingList(event), getAttendeesForEvent(event), getEventsForAttendee(attendee), findEvent(eventNumber), findAttendee(attendeeId) |

## 4. Identifying Inheritance — 15 points

| Superclass | Subclass(es) |
|---|---|
| Event | ProfessionalConference, TrainingWorkshop, SocialEvent |
| Attendee | IndividualAttendee, CorporateAttendee |

## 5. References and AI Documentation — 10 points

| Resource | URL |
|---|---|
| Claude (Anthropic), used through Claude Code in VS Code | https://github.com/Avhix22/LSP_REPO_Large_Scale_Programming/blob/main/src/org/howard/edu/lsp/assignment4/doc/AI_TRANSCRIPT.md |

Claude Code does not produce a public claude.ai share URL the way the web
chat interface does, so the full conversation is recorded word for word in
[AI_TRANSCRIPT.md](./AI_TRANSCRIPT.md) in this same directory, at the URL
above.

No other external resources were used.
